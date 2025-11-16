package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.config.RazorpayConfig;
import com.example.demo.dto.OrderDetailsDTO;
import com.example.demo.dto.OrderItemDTO;
import com.example.demo.dto.OrderStatusHistoryDTO;
import com.example.demo.dto.OrderSuccessDTO;
import com.example.demo.dto.PaymentOrderResponseDTO;
import com.example.demo.dto.PaymentVerificationResponseDTO;
import com.example.demo.entity.*;
import com.example.demo.repository.*;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class OrderServiceImplementation implements OrderService {

    @Autowired private CartRepository cartRepository;
    @Autowired private CartItemRepository cartItemRepository;
    @Autowired private OrderRepository orderRepository;
    @Autowired private OrderItemRepository orderItemRepository;
    @Autowired private PaymentRepository paymentRepository;
    @Autowired private RazorpayConfig razorpayConfig;
    @Autowired private UserDetailsRepository userDetailsRepository;
    @Autowired private OrderStatusHistoryRepository orderStatusHistoryRepository;
    @Autowired private ProductImageRepository productImageRepository;
    
    @Override
    public PaymentOrderResponseDTO createRazorpayOrder(HttpServletRequest request) throws Exception {
        User user = (User) request.getAttribute("authenticatedUser");
        if (user == null) {
            return new PaymentOrderResponseDTO("Unauthorized user", null, 0, null, null, 0, null, null, null);
        }

        Cart cart = cartRepository.findByUser(user);
        if (cart == null) {
            return new PaymentOrderResponseDTO("Cart not found", null, 0, null, null, 0, null, null, null);
        }

        List<CartItems> cartItems = cartItemRepository.findByCart_User(user);
        if (cartItems.isEmpty()) {
            return new PaymentOrderResponseDTO("Cart is empty", null, 0, null, null, 0, null, null, null);
        }

        double totalAmount = 0;
        for (CartItems item : cartItems) {
            totalAmount += item.getProduct().getPrice() * item.getQuantity();
        }

        UserDetails details = userDetailsRepository.findByuser(user);

        // ✅ Create local order
        Orders order = new Orders(user, totalAmount, details.getAddress(), LocalDateTime.now());
        orderRepository.save(order);

        for (CartItems ci : cartItems) {
            OrderItems orderItem = new OrderItems(order, ci.getProduct(), ci.getQuantity(), ci.getProduct().getPrice());
            orderItemRepository.save(orderItem);
        }

        //  Create Razorpay Orders
        RazorpayClient razorpay = new RazorpayClient(razorpayConfig.getKeyId(), razorpayConfig.getSecretKey());
       
        org.json.JSONObject orderRequest = new org.json.JSONObject();
//        add extract cost to it.....
        orderRequest.put("amount", (int) (totalAmount*100)); // paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "order_rcptid_" + order.getOrderid());
//        	rzpOrder order creation and data to database.......
        Order rzpOrder = razorpay.orders.create(orderRequest);

        // Save payment entry
        Payment payment = new Payment(order, totalAmount, PaymentMethod.Razorpay, PaymentStatus.Pending, LocalDateTime.now());
//        get here
        payment.setRazorpayOrderId(rzpOrder.get("id"));
        paymentRepository.save(payment);

        // Clear the cart after successful order creation
//        cartItemRepository.deleteAll(cartItems);

        return new PaymentOrderResponseDTO(
                "Orders created successfully",
                rzpOrder.get("id"),
                totalAmount,
                "INR",
//                signature
                razorpayConfig.getKeyId(),
                order.getOrderid(),
                details.getName(),
                user.getUseremail(),
                details.getContactnumber()
        );
    }

    @Override
    public PaymentVerificationResponseDTO verifyPayment(String orderId, String paymentId, String signature) {
        try {
            String body = orderId + "|" + paymentId;
            String expectedSignature = HmacSHA256(body, razorpayConfig.getSecretKey());

            if (expectedSignature.equals(signature)) {
                Payment payment = paymentRepository.findByRazorpayOrderId(orderId);
                payment.setStatus(PaymentStatus.Completed);
                payment.setPaymentDate(LocalDateTime.now());
                payment.setRazorpayPaymentId(paymentId);
                payment.setRazorpaySignature(signature);
                paymentRepository.save(payment);
          
                Cart cart = cartRepository.findByUser(payment.getOrder().getUser());
                if (cart != null) {
                    cartItemRepository.deleteAll(cartItemRepository.findByCart_User(cart.getUser()));
                }
                Orders order = payment.getOrder();
                OrderStatusHistory history = new OrderStatusHistory(order, OrderStatus.Processing, LocalDateTime.now());
                orderStatusHistoryRepository.save(history);
                return new PaymentVerificationResponseDTO("Payment verified successfully", true, paymentId, orderId);
            } else {
                return new PaymentVerificationResponseDTO("Payment verification failed", false, paymentId, orderId);
            }
        } catch (Exception e) {
            return new PaymentVerificationResponseDTO("Error verifying payment: " + e.getMessage(), false, paymentId, orderId);
        }
    }

    private String HmacSHA256(String data, String secret) throws Exception {
        javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA256");
        javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(secret.getBytes(), "HmacSHA256");
        mac.init(secretKeySpec);
        return new String(org.apache.commons.codec.binary.Hex.encodeHex(mac.doFinal(data.getBytes())));
    }

	@Override
	public List<OrderSuccessDTO> getOrderSuccess(User user) {
		
		List<Orders> order=orderRepository.findByuser(user);
		List<OrderSuccessDTO> list=new ArrayList<>();
		
		for(Orders o:order) {
			Payment payment= paymentRepository.findByorder(o);
			OrderStatusHistory status = orderStatusHistoryRepository.findByorder(o);
			if (payment != null && payment.getStatus() == PaymentStatus.Completed) {
	            list.add(new OrderSuccessDTO(
	            		o.getOrderid(),
	                payment.getRazorpayOrderId(),
	                o.getTotalamount(),
	                payment.getMethod().toString(),
	                payment.getStatus().toString(),
	                status != null ? status.getStatus().toString() : "PENDING",
	                o.getCreatedAt()
	            ));
	        }
		}
		return list;
	}



	@Override
	public OrderDetailsDTO getOrderDetails(int orderId, User user) {
	    Orders order = orderRepository.findById(orderId)
	        .orElseThrow(() -> new RuntimeException("Order not found"));
//
//	    if (!order.getUser().equals(user)) {
//	        throw new RuntimeException("Unauthorized access");
//	    }

	    List<OrderItems> orderItems = orderItemRepository.findByorder(order);
	    List<OrderStatusHistory> statusHistory = orderStatusHistoryRepository.findAllByorder(order);

	    List<OrderItemDTO> itemDTOs = new ArrayList<>();
	    for (OrderItems i : orderItems) {
	        List<ProductImage> imgs = productImageRepository.findByproduct(i.getProduct());
	        String imageUrl = imgs.isEmpty() ? null : imgs.get(0).getImageurl();

	        OrderItemDTO itemDto = new OrderItemDTO(
	            i.getProduct().getName(),
	            i.getQuantity(),
	            i.getPrice(),
	            imageUrl
	        );

	        itemDTOs.add(itemDto);
	    }

	    List<OrderStatusHistoryDTO> statusDTOs = new ArrayList<>();
	    for (OrderStatusHistory s : statusHistory) {
	        OrderStatusHistoryDTO statusDto = new OrderStatusHistoryDTO(
	            s.getStatus().toString(),
	            s.getUpdatedAt()
	        );
	        statusDTOs.add(statusDto);
	    }

	    return new OrderDetailsDTO(order.getOrderid(), itemDTOs, statusDTOs);
	}

}

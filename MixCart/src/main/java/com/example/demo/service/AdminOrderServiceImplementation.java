package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AdminOrderList;
import com.example.demo.dto.OrderDetailsDTO;
import com.example.demo.dto.OrderItemDTO;
import com.example.demo.dto.OrderStatusHistoryDTO;
import com.example.demo.dto.OrderSuccessDTO;
import com.example.demo.entity.OrderItems;
import com.example.demo.entity.OrderStatus;
import com.example.demo.entity.OrderStatusHistory;
import com.example.demo.entity.Orders;
import com.example.demo.entity.Payment;
import com.example.demo.entity.PaymentStatus;
import com.example.demo.entity.ProductImage;
import com.example.demo.entity.UserDetails;
import com.example.demo.repository.OrderItemRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.OrderStatusHistoryRepository;
import com.example.demo.repository.PaymentRepository;
import com.example.demo.repository.ProductImageRepository;
import com.example.demo.repository.UserDetailsRepository;

import jakarta.transaction.Transactional;

@Service
public class AdminOrderServiceImplementation implements AdminOrderService {
	
	OrderRepository orderRepository;
	OrderItemRepository orderItemRepository;
	PaymentRepository paymentRepository;
	OrderStatusHistoryRepository orderStatusHistoryRepository;
	ProductImageRepository productImageRepository;
	UserDetailsRepository userDetailsRepository;
	
	


	@Autowired
	public AdminOrderServiceImplementation(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
			PaymentRepository paymentRepository, OrderStatusHistoryRepository orderStatusHistoryRepository,
			ProductImageRepository productImageRepository, UserDetailsRepository userDetailsRepository) {
		super();
		this.orderRepository = orderRepository;
		this.orderItemRepository = orderItemRepository;
		this.paymentRepository = paymentRepository;
		this.orderStatusHistoryRepository = orderStatusHistoryRepository;
		this.productImageRepository = productImageRepository;
		this.userDetailsRepository = userDetailsRepository;
	}





	@Override
	public List<AdminOrderList> getAllOrder() {
		// TODO Auto-generated method stub
		List<Orders> order=orderRepository.findAll();
		List<AdminOrderList> list=new ArrayList<>();
		for(Orders ord:order) {
			Payment payment= paymentRepository.findByorder(ord);
			OrderStatusHistory status = orderStatusHistoryRepository.findByorder(ord);
			if (payment != null && payment.getStatus() == PaymentStatus.Completed) {
				OrderSuccessDTO orderpayment= new OrderSuccessDTO(
	            		ord.getOrderid(),
	                payment.getRazorpayOrderId(),
	                ord.getTotalamount(),
	                payment.getMethod().toString(),
	                payment.getStatus().toString(),
	                status != null ? status.getStatus().toString() : "PENDING",
	                ord.getCreatedAt()
	            );
				List<OrderItems> orderItems = orderItemRepository.findByorder(ord);
			    OrderStatusHistory statusHistory = orderStatusHistoryRepository.findByorder(ord);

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
			    OrderStatusHistoryDTO statusDto = new OrderStatusHistoryDTO(
			        		statusHistory.getStatus().toString(),
			        		statusHistory.getUpdatedAt());
			       
			    UserDetails detail=userDetailsRepository.findByuser(ord.getUser());
				list.add(new AdminOrderList(ord.getOrderid(),detail.getName(),orderpayment,itemDTOs,statusDto));
			}
		}
		return list;
	}

	@Override
	@Transactional
	public OrderStatusHistory changeOrderStatus(int orderId, String newStatus) {
		Orders order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
		OrderStatusHistory statusHistory = orderStatusHistoryRepository.findByorder(order);
		statusHistory.setStatus(OrderStatus.valueOf(newStatus));
		return orderStatusHistoryRepository.save(statusHistory);
	}
}

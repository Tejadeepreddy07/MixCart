import React, { useEffect, useState } from "react";
import axios from "axios";
import "../assets/CartPage.css";
import Header from "../components/Header";
import Footer from "../components/Footer";
import { FaArrowLeft } from "react-icons/fa";
import { createOrder, verifyPayment } from "../services/paymentService";
import { useNavigate } from "react-router-dom";

function CartPage() {
  const [cart, setCart] = useState(null);
  const [cartCount, setCartCount] = useState(0);
  const [username, setUsername] = useState("Teja");
  const BASE_URL = "http://localhost:9090/api/cart";
  const navigator=useNavigate();
  useEffect(() => {
    fetchCartItems();
  }, []);

  const fetchCartItems = async () => {
    try {
      const res = await axios.get(`${BASE_URL}/items`, { withCredentials: true });
      // if(res.data.err){
      //   navigator("/")
      // }
      setCart(res.data);
      setCartCount(res.data.items.length);
    } catch (err) {
      console.log("Error fetching cart:", err);
       navigator("/")
    }
  };

  const handleRemove = async (productId) => {
    try {
      const res = await axios.delete(`${BASE_URL}/remove/${productId}`, { withCredentials: true });
      setCart(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const handleAdd = async (productId) => {
    try {
      const res = await axios.post(`${BASE_URL}/add/${productId}`, {}, { withCredentials: true });
      setCart(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const handleClearCart = async () => {
    try {
      await axios.delete(`${BASE_URL}/clear`, { withCredentials: true });
      fetchCartItems();
    } catch (err) {
      console.error(err);
    }
  };

  // 🔹 Razorpay Checkout Function
  const handlePayment = async () => {
  try {
    const res = await createOrder();
    const data = res.data;

    if (!data.razorpayOrderId) {
      alert("Error: " + data.message);
      return;
    }

    // const totalPayable = data.amount + 370;
    // step 1:Prepare the Razorpay options  This sets up the configuration required for Razorpay’s payment popup. key and value pair  formate 
    const options = {
      key: data.key, // ✅ matches backend field
      amount: data.amount*100, // convert to paise (since backend sends in ₹)
      currency: data.currency,
      name: "MixCart",
      description: "Order Payment",
      order_id: data.razorpayOrderId, // ✅ correct ID
      // Step 3: Razorpay calls the handler function after payment If payment succeeds, Razorpay automatically calls:
      handler: async function (response) {
        try {
          // Step 4: Verify payment with your backend at backend
          const verifyRes = await verifyPayment(
            response.razorpay_order_id,
            response.razorpay_payment_id,
            response.razorpay_signature
          );
          console.log(verifyRes.data.verified)
           if (verifyRes.data.verified) {
            alert("✅ Payment Successful!");
            window.location.href = "/home"; // redirect
          } else {
            alert("❌ Payment verification failed!");
          }
        } catch (error) {
          alert("Verification failed");
          console.error(error);
        }
      },
      prefill: {
        name: data.name,
        email: data.email,
        contact: data.contact,
      },
      theme: {
        color: "#6f42c1",
      },
      modal: {
        ondismiss: function () {
          alert("Payment popup closed or cancelled.");
        },
      },
    };

    // step 2:Open Razorpay checkout popup This triggers Razorpay’s UI.

// User chooses payment method (UPI, Card, Wallet, etc.).

// Razorpay processes payment securely.
    const rzp = new window.Razorpay(options);
    rzp.open();
  } catch (error) {
    console.error("Error creating Razorpay order:", error);
    alert("Failed to start payment");
  }
};


  return (
    <>
      <Header cartCount={cartCount} username={username} />

      <div className="cart-layout">
        <div className="continue-shopping" onClick={() => window.history.back()}>
          <FaArrowLeft /> Shopping Continue
        </div>

        <h2 className="title">Shopping Cart</h2>

        <div className="cart-wrapper">
          <div className="cart-left">
            {cart?.items?.length ? (
              cart.items.map((item) => (
                <div className="cart-card" key={item.productId}>
                  <img src={item.imageUrl[0]} alt={item.productName} />
                  <div className="cart-details">
                    <h3>{item.productName}</h3>
                    <p>{item.description}</p>

                    <div className="qty-box">
                      <button onClick={() => handleRemove(item.productId)}>-</button>
                      <span>{item.quantity}</span>
                      <button onClick={() => handleAdd(item.productId)}>+</button>
                    </div>

                    <p className="price">₹ {item.price * item.quantity}</p>
                  </div>
                </div>
              ))
            ) : (
              <p style={{color:"white"}} className="empty-msg">Your cart is empty 😢</p>
            )}
          </div>

          <div className="cart-right">
            <h3>Order Summary</h3>
            <div className="summary-box">
              <div className="summary-row">
                <span>Subtotal</span>
                <span>₹ {cart?.grandTotal?.toFixed(2)}</span>
              </div>
{/* 
              <div className="summary-row">
                <span>Shipping</span>
                <span>₹ 370.00</span>
              </div> */}

              <hr />

              <div className="summary-row total">
                <span>Total</span>
                <span>₹ {cart?.grandTotal?.toFixed(2)}</span>
              </div>

              {/* 🔹 Payment Button */}
              <button className="checkout-btn" onClick={handlePayment}>
                Proceed to Payment
              </button>

              <button
                style={{ background: "red" }}
                className="checkout-btn"
                onClick={handleClearCart}
              >
                Clear Cart
              </button>
            </div>
          </div>
        </div>
      </div>

      <Footer />
    </>
  );
}

export default CartPage;

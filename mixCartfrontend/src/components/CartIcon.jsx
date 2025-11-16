import React from 'react';
import { useNavigate } from 'react-router-dom';
import { FaShoppingCart } from "react-icons/fa";

export default function CartIcon({ cartCount }) {
  const navigate = useNavigate();

  const handleCartClick = () => {
    navigate('/cart');
  };

  return (

<div
  className="cart-icon mx-3 d-flex align-items-center"
  onClick={handleCartClick}
  style={{
    cursor: "pointer",
    color: "white",
    position: "relative",
    fontSize: "1.8rem",
  }}
>
  {/* Cart icon */}
  <FaShoppingCart />

  {/* Cart count suffix */}
  {cartCount > 0 && (
    <span
      className="cart-count ms-1"
      style={{
        background: "#ff007f",
        borderRadius: "50%",
        padding: "2px 7px",
        fontSize: "0.75rem",
        color: "#fff",
        fontWeight: "bold",
        position: "absolute",
        top: "-8px",
        right: "-10px",
        minWidth: "18px",
        textAlign: "center",
      }}
    >
      {cartCount}
    </span>
  )}
</div>

  );
}

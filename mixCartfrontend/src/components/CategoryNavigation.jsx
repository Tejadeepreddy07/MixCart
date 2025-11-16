import React from "react";
import "../assets/styles.css";
import { FaTshirt, FaShoppingBag, FaMobileAlt, FaLaptop, FaCogs,FaShoePrints   } from "react-icons/fa";

export default function CategoryNavigation({ onCategoryClick }) {
  const categories = [
    { name: "Shirts", icon: <FaTshirt /> },
    { name: "Pants", icon: <FaShoppingBag /> },
    { name: "Accessories", icon: <FaCogs /> },
    { name: "Mobile", icon: <FaMobileAlt /> },
    { name: "Electronics", icon: <FaLaptop /> },
    { name: "Shoes", icon: <FaShoePrints /> },
  ];

  return (
    <div className="grand-banner">
      <div className="banner-title">Shop by Category</div>
      <div className="category-container">
        {categories.map((cat, index) => (
          <button
            key={index}
            className="category-card"
            onClick={() => onCategoryClick(cat.name)}
          >
            <span className="category-icon">{cat.icon}</span>
            <span className="category-text">{cat.name}</span>
          </button>
        ))}
      </div>
    </div>
  );
}

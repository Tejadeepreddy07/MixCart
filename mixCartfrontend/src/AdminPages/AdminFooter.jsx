import React from "react";
import "../assets/admin.css";

export default function AdminFooter() {
  return (
   <footer className="footer bg-dark text-light py-3 mt-4">
      <div className="container d-flex justify-content-between align-items-center">
        <div>
          <h6>ShopEase</h6>
          <p className="mb-0 small">Your one-stop shop for all your needs</p>
        </div>
        <div>
          <a href="#" className="text-light mx-2">About Us</a>
          <a href="#" className="text-light mx-2">Terms</a>
          <a href="#" className="text-light mx-2">Privacy</a>
        </div>
      </div>
      <div className="text-center small mt-2">
        © {new Date().getFullYear()} ShopEase. All rights reserved.
      </div>
    </footer>
  );
}

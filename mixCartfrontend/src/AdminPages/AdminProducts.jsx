
import React, { useEffect, useState } from "react";
import axios from "axios";
import "../assets/admin.css";
import Footer from "../components/Footer";
import AdminHeader from "../AdminPages/AdminHeader";
import AdminFooter from "../AdminPages/AdminFooter";


import { FaArrowLeft } from "react-icons/fa";
import { useNavigate } from "react-router-dom";
export default function AdminProducts() {
  

  const navigator=useNavigate();
  
 

 
  return (
    <div className="admin-container">

      <AdminHeader/>

       <div className="continue-shopping" onClick={() => window.history.back()} style={{marginTop:"20px"}}>
                    <FaArrowLeft /> Go Back
                  </div>
      {/* DASHBOARD TITLE */}
      <h1 className="admin-title">Products</h1>

      {/* CARDS */}
      <div className="admin-grid">

        <div className="admin-card" onClick={()=>{navigator("/admin-products-all")}}>
          <h3>All Products</h3>
        </div>

        <div className="admin-card" onClick={()=>{navigator("/admin-products-add")}}>
          <h3>Add Product</h3>
        </div>

      </div>


    <AdminFooter/>
        {/* <div style={{bottom:0}}>
            <Footer/>
        </div> */}
      {/* FOOTER
      <footer className="admin-footer">
        © {new Date().getFullYear()} MixCart Admin Panel — All Rights Reserved.
      </footer> */}
    </div>
  );
}

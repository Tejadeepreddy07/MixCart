
import React, { useEffect, useState } from "react";
import axios from "axios";
import "../assets/admin.css";
import Footer from "../components/Footer";
import AdminHeader from "../AdminPages/AdminHeader";
import AdminFooter from "../AdminPages/AdminFooter";
import { useNavigate } from "react-router-dom";
export default function Adminhome() {
  const [stats, setStats] = useState({
    users: 0,
    orders: 0,
    products: 0,
    revenue: 0,
  });

  const navigator=useNavigate();
  
 

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const res = await axios.get("http://localhost:9090/admin/dashboard/stats", {
          withCredentials: true,
        });
        setStats(res.data);
      } catch (e) {
        console.log(e);
      }
    };
    fetchStats();
  }, []);

  return (
    <div className="admin-container">

      <AdminHeader/>

      {/* DASHBOARD TITLE */}
      <h1 className="admin-title">Admin Dashboard</h1>

      {/* CARDS */}
      <div className="admin-grid">

        <div className="admin-card" onClick={()=>{navigator("/admin-user")}}>
          <h3>Total Users</h3>
          <p className="count">{stats.users}</p>
        </div>

        <div className="admin-card" onClick={()=>{navigator("/admin-products")}}>
          <h3>Total Products</h3>
          <p className="count">{stats.products}</p>
        </div>

        <div className="admin-card" onClick={()=>{navigator("/admin-order")}}>
          <h3>Total Orders</h3>
          <p className="count">{stats.orders}</p>
        </div>

        <div className="admin-card" onClick={()=>{navigator("/admin-report")}}>
          <h3>Total Revenue</h3>
          <p className="count">₹{stats.revenue}</p>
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

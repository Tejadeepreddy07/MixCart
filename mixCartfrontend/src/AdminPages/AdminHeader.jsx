import React from "react";
import "../assets/admin.css";
import axios from "axios";

export default function AdminHeader() {
    const logout = async () => {
        await axios.post("http://localhost:9090/api/auth/logout", {}, { withCredentials: true });
        window.location.href = "/";
    };
    return (
        <header className="admin-header">
            <h2>MixCart Admin Panel</h2>
            <button className="logout-btn" onClick={logout}>Logout</button>
        </header>
    );
}

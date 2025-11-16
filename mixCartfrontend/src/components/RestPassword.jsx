import React, { useState } from "react";
import axios from "axios";
import "../assets/styles.css";
import { useNavigate } from "react-router-dom";
import Footer from "./Footer";
import { FaArrowLeft } from "react-icons/fa";
import Header from "./Header";

export default function ResetPassword() {
    const [oldPassword, setOldPassword] = useState("");
    const [newPassword, setNewPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");
    const [message, setMessage] = useState("");
    const navigate = useNavigate();

    const handleResetPassword = async (e) => {
        e.preventDefault();

        if (newPassword !== confirmPassword) {
            setMessage("❌ New password and confirm password do not match");
            return;
        }

        try {
            const res = await axios.put(
                "http://localhost:9090/api/auth/user/reset",
                {
                    oldPassword,
                    newPassword,
                },
                { withCredentials: true }
            );

            setMessage(res.data.message);
            if(res.data.message==="Password updated successfully"){
                setTimeout(() => navigate("/profile"), 2000);
            }
        } catch (error) {
            if (error.response && error.response.data?.message) {
                setMessage("⚠️ " + error.response.data.message);
            } else {
                setMessage("❌ Something went wrong. Try again.");
            }
        }
    };

    return (
        <div className="profile-page">
            {/* Header */}
            <Header />
            <div className="continue-shopping" onClick={() => navigate("/profile")}>
                <FaArrowLeft /> Go Back
            </div>
            {/* Reset Password Card */}
            <div className="profile-card">
                <h2>Reset Password</h2>
                <form onSubmit={handleResetPassword}>
                    <div className="form-group">
                        <label>Old Password</label>
                        <input
                            type="password"
                            placeholder="Enter old password"
                            value={oldPassword}
                            onChange={(e) => setOldPassword(e.target.value)}
                            required
                        />
                    </div>

                    <div className="form-group">
                        <label>New Password</label>
                        <input
                            type="password"
                            placeholder="Enter new password"
                            value={newPassword}
                            onChange={(e) => setNewPassword(e.target.value)}
                            required
                        />
                    </div>

                    <div className="form-group">
                        <label>Confirm New Password</label>
                        <input
                            type="password"
                            placeholder="Confirm new password"
                            value={confirmPassword}
                            onChange={(e) => setConfirmPassword(e.target.value)}
                            required
                        />
                    </div>

                    {message && <p className="message-text">{message}</p>}

                    <div className="profile-buttons">
                        <button type="submit" className="btn-update">
                            Update Password
                        </button>
                        <button
                            type="button"
                            className="btn-password"
                            onClick={() => navigate("/profile")}
                        >
                            Cancel
                        </button>
                    </div>
                </form>
            </div>

            <Footer />
            {/* Footer */}
            {/* <footer className="profile-footer">
        <p>© 2025 MixCart. All rights reserved.</p>
      </footer> */}
        </div>
    );
}

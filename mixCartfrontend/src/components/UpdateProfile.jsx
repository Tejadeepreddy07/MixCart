import React, { useState, useEffect } from "react";
import axios from "axios";
import "../assets/styles.css";
import { useNavigate } from "react-router-dom";
import Footer from "./Footer";
import Header from "./Header";
import { FaArrowLeft } from "react-icons/fa";

export default function UpdateProfile() {
  const [profile, setProfile] = useState({
    name: "",
    address: "",
    contactNumber: "",
    email: "",
    role: "",
  });

  const [message, setMessage] = useState("");
  const navigate = useNavigate();

 
  useEffect(() => {
    axios
      .get("http://localhost:9090/api/auth/user/profile", { withCredentials: true })
      .then((res) => {
        if (res.data && res.data.obj) {
          setProfile(res.data.obj);
        }
      })
      .catch(() => setMessage("⚠️ Failed to load profile"));
  }, []);

  
  const handleChange = (e) => {
    setProfile({ ...profile, [e.target.name]: e.target.value });
  };

  
  const handleUpdate = async (e) => {
    e.preventDefault();
    try {
      const res = await axios.put(
        "http://localhost:9090/api/auth/user/update",
        profile,
        { withCredentials: true }
      );

      if (res.data && res.data.obj) {
        setMessage("✅ Profile updated successfully!");
      } else {
        setMessage("⚠️ Failed to update profile.");
      }
    } catch (err) {
      setMessage("❌ Error updating profile.");
    }
  };

  return (
    <div className="profile-page">
      <Header/>

<div className="continue-shopping" onClick={() =>navigate("/profile")}>
                  <FaArrowLeft /> Go Back
                </div>
      {/* Update Profile Card */}
      <div className="profile-card">
        <h2>Update Profile</h2>

        <form onSubmit={handleUpdate}>
          <div className="form-group">
            <label>Name</label>
            <input
              name="name"
              type="text"
              placeholder="Enter your name"
              value={profile.name}
              onChange={handleChange}
            />
          </div>

          <div className="form-group">
            <label>Address</label>
            <input
              name="address"
              type="text"
              placeholder="Enter your address"
              value={profile.address}
              onChange={handleChange}
            />
          </div>

          <div className="form-group">
            <label>Contact Number</label>
            <input
              name="contactNumber"
              type="text"
              placeholder="Enter contact number"
              value={profile.contactNumber}
              onChange={handleChange}
            />
          </div>

          <div className="form-group">
            <label>Email</label>
            <input
              name="email"
              type="email"
              placeholder="Enter your email"
              value={profile.email}
              onChange={handleChange}
            />
          </div>

          {/* <div className="form-group readonly">
            <label>Role</label>
            <input
              name="role"
              type="text"
              value={profile.role}
              readOnly
              className="readonly-field"
            />
          </div> */}

          {message && <p className="message-text">{message}</p>}

          <div className="profile-buttons">
            <button type="submit" className="btn-update">
              Update
            </button>
            <button
              type="button"
              className="btn-password"
              onClick={() => navigate("/reset-password")}
            >
              Reset Password
            </button>
          </div>
        </form>
      </div>

      <Footer/>
    </div>
  );
}

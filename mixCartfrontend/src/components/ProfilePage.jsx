import React, { useEffect, useState } from "react";
import axios from "axios";
import "../assets/styles.css";
import { useNavigate } from "react-router-dom";
import Header from "./Header";
import Footer from "./Footer";
import { FaArrowLeft } from "react-icons/fa";

export default function ProfilePage() {
  const [profile, setProfile] = useState(null);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const res = await axios.get("http://localhost:9090/api/auth/user/profile", {
          withCredentials: true,
        });
        setProfile(res.data.obj);
        console.log(res.data.obj)
      } catch (error) {
        console.error("Error fetching profile:", error);
        navigate("/")
      } finally {
        setLoading(false);
      }
    };
    fetchProfile();
  }, []);

  if (loading) return <h3 className="loading">Loading profile...</h3>;
  if (!profile) return <h3 className="unauthorized">Unauthorized User</h3>;

  const handleUpdate = () => {
    navigate("/update-profile");
  };

  const handlePasswordReset = () => {
    navigate("/reset-password");
  };

  return (
    <div className="profile-page">
      {/* Header
      <header className="profile-header">
        <h1>MixCart</h1>
      </header> */}
      <Header/>

        {/* <div className="continue-shopping" onClick={() => window.history.back()}>
                  <FaArrowLeft /> Shopping Continue
                </div> */}

        <div className="continue-shopping" onClick={() => navigate("/home")}>
                  <FaArrowLeft /> Go Back
                </div>

      {/* Profile Card */}
      <div className="profile-card">
  <div className="profile-avatar">
    <img src="/assets/avatar.png" alt="User" />
  </div>
  <h2 className="profile-name">{profile.name}</h2>

  <div className="profile-info">
    <p><strong>Email:</strong> {profile.email}</p>
    <p><strong>Address:</strong> {profile.address}</p>
    <p><strong>Contact:</strong> {profile.contactNumber}</p>
    {/* <p><strong>Role:</strong> {profile.roleName}</p> */}
  </div>

  <div className="profile-buttons">
    <button className="btn-update" onClick={handleUpdate}>Update Profile</button>
    <button className="btn-password" onClick={handlePasswordReset}>Reset Password</button>
  </div>
</div>

    <Footer/>
      {/* Footer
      <footer className="profile-footer">
        <p>© 2025 MixCart. All rights reserved.</p>
      </footer> */}
    </div>
  );
}

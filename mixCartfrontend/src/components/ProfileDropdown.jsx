import React, { useState } from 'react';
import '../assets/styles.css';
import { useNavigate } from "react-router-dom";
import axios from 'axios';
import { FaUserCircle } from 'react-icons/fa';

export default function ProfileDropdown({ username }) {
  const [isOpen, setIsOpen] = useState(false);

  const navigator=useNavigate();
  const toggleDropdown = () => setIsOpen(!isOpen);

  const handleLogout = async() => {
    try{
      const  res= axios.post("http://localhost:9090/api/auth/logout",{},{withCredentials:true})
      // console.log(res.data)
      navigator('/')
    }
    catch(e){
      console.log(e)
    }
    // later connect with backend logout API
  };
   const handleOrder = () => {
    navigator('/order')
  };

  const handleProfile=()=>{
    navigator('/profile');
    console.log(username)
  }

  return (
    <div className="dropdown text-end">
       <FaUserCircle
        size={42}
        color="#fff"
        onClick={toggleDropdown}
        style={{
          cursor: 'pointer',
          transition: 'transform 0.2s ease',
        }}
        // onMouseEnter={(e) => (e.target.style.transform = 'scale(1.1)')}
        // onMouseLeave={(e) => (e.target.style.transform = 'scale(1)')}
      />
      {isOpen && (
        <div className="dropdown-menu show position-absolute end-0 mt-2">
            {/* api for profile */}
         <div className="dropdown-item fw-bold">
            Hi, {username || 'User'}
          </div>
          <button className="dropdown-item fw-bold" onClick={handleProfile}>
            View Profile
          </button>
          <button className="dropdown-item mb-0 fw-bold" onClick={handleOrder}>
           My Orders
          </button>
          <hr className="dropdown-divider" />
          <button className="dropdown-item text-danger" onClick={handleLogout}>
            Logout
          </button>
        </div>
      )}
    </div>
  );
}

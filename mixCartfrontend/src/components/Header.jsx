import React, { useState } from 'react';
import CartIcon from './CartIcon';
import ProfileDropdown from './ProfileDropdown';
import { useNavigate } from "react-router-dom";
import '../assets/styles.css';

export default function Header({ cartCount}) {
  const navigator=useNavigate();
  const username = localStorage.getItem("username");
  // const [userName,setUsername]=useState(username)
  return (
    <header className="header bg-dark text-white py-3 px-4 d-flex justify-content-between align-items-center">
      <h3 className="m-0" onClick={()=>{navigator("/home")}} style={{cursor:"pointer"}}>MixCart</h3>
      <div className="header-actions d-flex align-items-center">
        <CartIcon cartCount={cartCount} />
        <ProfileDropdown username={username} />
      </div>
    </header>
  );
}

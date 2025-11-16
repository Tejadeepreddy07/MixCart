import React, { useEffect, useState } from "react";
import AdminHeader from "./AdminHeader";
import AdminFooter from "./AdminFooter";
import { FaArrowLeft } from "react-icons/fa";

export default function AdminUsers() {
  const [users, setUsers] = useState([]);

  useEffect(() => {
    fetch("http://localhost:9090/admin/user/all", {
      credentials: "include"
    })
      .then((res) => res.json())
      .then((data) => setUsers(data))
      .catch((err) => console.log(err));
  }, []);

  return (
    <div>
      <AdminHeader />

    <div className="continue-shopping" onClick={() => window.history.back()} style={{marginTop:"20px"}}>
              <FaArrowLeft /> Go Back
            </div>
      <div className="container" style={{marginTop:"20px"}}>
        <div className="row">
          {users.map((u, idx) => (
            <div key={idx} className="col-md-6 col-lg-6 mb-4">
              <div className="card shadow p-3" style={{ borderRadius: "12px" }}>
                <h5 className="fw-bold">{u.name || "No Name"}</h5>
                <p><strong>Email:</strong> {u.email}</p>
                <p><strong>Contact:</strong> {u.contactNumber}</p>
                <p><strong>Address:</strong> {u.address}</p>
                <p><strong>Role:</strong> {u.roleName}</p>
              </div>
            </div>
          ))}
        </div>
      </div>

      <AdminFooter />
    </div>
  );
}

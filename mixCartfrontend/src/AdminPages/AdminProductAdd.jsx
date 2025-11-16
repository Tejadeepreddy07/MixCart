import React, { useState } from "react";
import AdminHeader from "./AdminHeader";
import AdminFooter from "./AdminFooter";
import { FaArrowLeft } from "react-icons/fa";

export default function AdminProductAdd() {
  const [form, setForm] = useState({
    name: "",
    description: "",
    categoryname: "",
    price: "",
    stock: "",
    imageurl: "",
  });

  const handleSubmit = (e) => {
    e.preventDefault();

    fetch("http://localhost:9090/admin/product/add", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      credentials: "include",
      body: JSON.stringify(form),
    })
      .then((res) => res.json())
      .then(() => {
        alert("Product Added Successfully")

      });
  };

  return (
    <div>
      <AdminHeader />

<div className="continue-shopping" onClick={() => window.history.back()} style={{marginTop:"20px"}}>
                    <FaArrowLeft /> Go Back
                  </div>
      <div className="container mt-3">
        <h4 style={{textAlign:"center"}}>Add Product</h4>
        <form onSubmit={handleSubmit} style={{color:"black"}}>
         <div className="col-md-6 mb-3">
    <label className="form-label" style={{color:"black"}}>Name</label>
    <input
      className="form-control"
      value={form.name}
      onChange={(e) => setForm({ ...form, name: e.target.value })}
    />
  </div>

  {/* Description */}
  <div className="col-md-6 mb-3">
    <label className="form-label" style={{color:"black"}}>Description</label>
    <input
      className="form-control"
      value={form.description}
      onChange={(e) => setForm({ ...form, description: e.target.value })}
    />
  </div>

  {/* Category SELECT */}
  <div className="col-md-6 mb-3">
    <label className="form-label" style={{color:"black"}}>Category</label>
    <select
      className="form-select"
      value={form.categoryname}
      onChange={(e) => setForm({ ...form, categoryname: e.target.value })}
    >
      <option value="">Select Category</option>
      <option value="Shirts">Shirts</option>
      <option value="Pants">Pants</option>
      <option value="Accessories">Accessories</option>
      <option value="Mobile">Mobile</option>
      <option value="Electronics">Electronics</option>
      <option value="Shoes">Shoes</option> {/* NEW */}
    </select>
  </div>

  {/* Price */}
  <div className="col-md-6 mb-3" >
    <label className="form-label" style={{color:"black"}}>Price</label>
    <input
      className="form-control"
      value={form.price}
      onChange={(e) => setForm({ ...form, price: e.target.value })}
    />
  </div>

  {/* Stock */}
  <div className="col-md-6 mb-3">
    <label className="form-label"style={{color:"black"}}>Stock</label>
    <input
      className="form-control"
      value={form.stock}
      onChange={(e) => setForm({ ...form, stock: e.target.value })}
    />
  </div>
  <div className="col-md-6 mb-3">
    <label className="form-label" style={{color:"black"}}>Image Url</label>
    <input
      className="form-control"
      value={form.imageurl}
      onChange={(e) => setForm({ ...form, imageurl: e.target.value })}
    />
  </div>
          <button className="btn btn-primary">Add Product</button>
        </form>
      </div>

      <AdminFooter />
    </div>
  );
}

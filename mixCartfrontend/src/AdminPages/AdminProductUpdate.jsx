import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import AdminHeader from "./AdminHeader";
import AdminFooter from "./AdminFooter";
import { useNavigate,useLocation } from "react-router-dom";
import { FaArrowLeft } from "react-icons/fa";

export default function AdminProductUpdate() {
  const { productId } = useParams();
  const [form, setForm] = useState(null);

   const navigator=useNavigate();
  const location= useLocation();
  // Fetch product data by ID
  useEffect(() => {
    fetch(`http://localhost:9090/admin/product/${location.state?.id}`, {
      credentials: "include",
    })
      .then((res) => res.json())
      .then((data) => {
        const p = data.data;
        console.log(p)
        setForm({
          name: p.name,
          description: p.description,
          categoryname: p.categoryname,
          price: p.price,
          stock: p.stock,
          imageurl: p.images?.length > 0 ? p.images[0] : "",
        });
      });
  }, [productId]);

  // Submit update
  const handleSubmit = (e) => {
    e.preventDefault();

    fetch(`http://localhost:9090/admin/product/update/${location.state?.id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      credentials: "include",
      body: JSON.stringify(form),
    })
      .then((res) => res.json())
      .then(() => alert("Updated Successfully"));
  };

  if (!form) return <p>Loading...</p>;

  return (
    <div>
      <AdminHeader />

<div className="continue-shopping" onClick={() => window.history.back()} style={{marginTop:"20px"}}>
                    <FaArrowLeft /> Go Back
                  </div>
      <div className="container mt-4">
        <h3 className="mb-3" style={{textAlign:"center"}}>Update Product</h3>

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
  <div className="col-md-6 mb-3">
    <label className="form-label" style={{color:"black"}}>Price</label>
    <input
      className="form-control"
      value={form.price}
      onChange={(e) => setForm({ ...form, price: e.target.value })}
    />
  </div>

  {/* Stock */}
  <div className="col-md-6 mb-3">
    <label className="form-label" style={{color:"black"}}>Stock</label>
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
          <button className="btn btn-primary">Update Product</button>
        </form>
      </div>

      <AdminFooter />
    </div>
  );
}

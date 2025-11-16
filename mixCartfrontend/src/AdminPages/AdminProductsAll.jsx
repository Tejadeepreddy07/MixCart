import React, { useEffect, useState } from "react";
import AdminHeader from "./AdminHeader";
import AdminFooter from "./AdminFooter";
import { useNavigate } from "react-router-dom";
import { FaArrowLeft } from "react-icons/fa";

const PAGE_SIZE = 6;

export default function AdminProductsAll() {
  const [products, setProducts] = useState([]);
  const [category, setCategory] = useState("");
  const [page, setPage] = useState(1);

  const navigate = useNavigate();

  // Fetch products
  const fetchProducts = () => {
    let url = "http://localhost:9090/admin/product/all";
    if (category) url += `?category=${category}`;

    fetch(url, { credentials: "include" })
      .then((res) => res.json())
      .then((data) => {
        if (data?.data?.products) {
          setProducts(data.data.products);
        } else {
          setProducts([]);
        }
      });
  };

  // Fetch when category changes
  useEffect(() => {
    setPage(1); // reset to first page
    fetchProducts();
  }, [category]);

  // Pagination logic
  const filtered = products;
  const totalPages = Math.max(1, Math.ceil(filtered.length / PAGE_SIZE));
  const pageItems = filtered.slice((page - 1) * PAGE_SIZE, page * PAGE_SIZE);

  // Delete product
  const deleteProduct = (id) => {
    if (!window.confirm("Delete this product?")) return;

    fetch(`http://localhost:9090/admin/product/delete/${id}`, {
      method: "DELETE",
      credentials: "include",
    })
      .then((res) => res.json())
      .then(() => fetchProducts());
  };

  return (
    <div>
      <AdminHeader />

      <div
        className="continue-shopping"
        onClick={() => window.history.back()}
        style={{ marginTop: "20px" }}
      >
        <FaArrowLeft /> Go Back
      </div>

      <div className="container">
        <div className="d-flex justify-content-between align-items-center my-3">
          <h4>Product List</h4>

          <select
            className="form-select w-25"
            value={category}
            onChange={(e) => setCategory(e.target.value)}
          >
            <option value="">All Categories</option>
            <option value="Shirt">Shirt</option>
            <option value="Pants">Pants</option>
            <option value="Accessories">Accessories</option>
            <option value="Shoes">Shoes</option>
            <option value="Mobile">Mobile</option>
            <option value="Electronics">Electronics</option>
          </select>
        </div>

        <div className="row">
          {pageItems.map((p) => (
            <div key={p.product_id} className="col-md-6 col-lg-4 mb-3">
              <div className="card shadow p-3">
                <img
                  src={p.images?.[0]}
                  alt="Product"
                  className="img-fluid rounded"
                  style={{ height: "200px", objectFit: "cover" }}
                />

                <h5 className="mt-2">{p.name}</h5>
                <p>{p.description}</p>
                <p className="fw-bold">₹ {p.price}</p>
                <p>Stock: {p.stock}</p>

                <div className="d-flex gap-2">
                  <button
                    className="btn btn-warning"
                    onClick={() =>
                      navigate("/admin-products-update", {
                        state: { id: p.product_id },
                      })
                    }
                  >
                    Update
                  </button>
                  <button
                    className="btn btn-danger"
                    onClick={() => deleteProduct(p.product_id)}
                  >
                    Delete
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>

        {/* Pagination */}
        <div className="pagination-row text-center my-3">
          <button
            className="btn btn-secondary mx-2"
            disabled={page <= 1}
            onClick={() => setPage((p) => p - 1)}
          >
            Prev
          </button>

          <span>
            Page {page} / {totalPages}
          </span>

          <button
            className="btn btn-secondary mx-2"
            disabled={page >= totalPages}
            onClick={() => setPage((p) => p + 1)}
          >
            Next
          </button>
        </div>
      </div>

      <AdminFooter />
    </div>
  );
}

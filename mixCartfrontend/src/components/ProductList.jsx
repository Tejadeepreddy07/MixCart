import React, { useState, useEffect } from 'react';
import '../assets/styles.css';

export default function ProductList({ products, onAddToCart }) {
  const PAGE_SIZE = 8;               // Number of products per page
  const [page, setPage] = useState(1);

  // Reset to page 1 when products change
  useEffect(() => {
    setPage(1);
  }, [products]);

  if (!products || products.length === 0) {
    return <p className="text-center mt-4">No products available.</p>;
  }

  // Pagination logic
  const totalPages = Math.max(1, Math.ceil(products.length / PAGE_SIZE));
  const pageItems = products.slice((page - 1) * PAGE_SIZE, page * PAGE_SIZE);

  return (
    <div className="container mt-3">

      {/* Product List */}
      <div className="row">
        {pageItems.map((product) => (
          <div className="col-md-3 mb-4" key={product.product_id}>
            <div className="card h-100 text-center shadow-sm">
              <img
                src={product.images?.[0]}
                className="card-img-top"
                alt={product.name}
                // style={{ height: "200px", objectFit: "cover" }}
              />
              <div className="card-body">
                <h5 className="card-title">{product.name}</h5>
                <p className="card-text text-success fw-bold">₹{product.price}</p>
                <button
                  className="btn btn-primary"
                  onClick={() => onAddToCart(product.product_id)}
                >
                  Add to Cart
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>

      {/* Pagination */}
      <div className="text-center my-3">
        <button
          className="btn btn-outline-secondary mx-1"
          disabled={page <= 1}
          onClick={() => setPage(p => p - 1)}
        >
          Prev
        </button>

        <span className="mx-2">
          Page {page} / {totalPages}
        </span>

        <button
          className="btn btn-outline-secondary mx-1"
          disabled={page >= totalPages}
          onClick={() => setPage(p => p + 1)}
        >
          Next
        </button>
      </div>

    </div>
  );
}

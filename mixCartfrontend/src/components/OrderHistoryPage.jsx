import React, { useEffect, useState } from "react";
import axios from "axios";
import Header from "../components/Header";
import Footer from "../components/Footer";
import { FaArrowLeft } from "react-icons/fa";
import { useNavigate } from "react-router-dom";
import "../assets/OrderHistory.css";

function OrderHistoryPage() {
  const [orders, setOrders] = useState([]);
  const [filteredOrders, setFilteredOrders] = useState([]);
  const [selectedOrderId, setSelectedOrderId] = useState(null);
  const [orderDetails, setOrderDetails] = useState(null);

  const [search, setSearch] = useState("");
  const [statusFilter, setStatusFilter] = useState("All");
  const [currentPage, setCurrentPage] = useState(1);
  const itemsPerPage = 5;

  const navigate = useNavigate();

  useEffect(() => {
    fetchOrders();
  }, []);

  useEffect(() => {
    applyFilters();
  }, [orders, search, statusFilter]);

  const fetchOrders = async () => {
    try {
      const res = await axios.get("http://localhost:9090/api/order/success", {
        withCredentials: true,
      });
      setOrders(res.data);
    } catch (err) {
      console.log("Error fetching orders:", err);
      navigate("/");
    }
  };

  const fetchOrderDetails = async (id) => {
    if (selectedOrderId === id) {
      setSelectedOrderId(null);
      setOrderDetails(null);
      return;
    }

    try {
      const res = await axios.get(`http://localhost:9090/api/order/details/${id}`, {
        withCredentials: true,
      });
      setSelectedOrderId(id);
      setOrderDetails(res.data);
    } catch (err) {
      console.log("Error fetching order details:", err);
    }
  };

  const applyFilters = () => {
    let data = [...orders];

    if (search.trim() !== "") {
      data = data.filter(
        (o) =>
          `${o.orderrecptid}`.toLowerCase().includes(search.toLowerCase()) ||
          o.paymentMethod.toLowerCase().includes(search.toLowerCase())
      );
    }

    if (statusFilter !== "All") {
      data = data.filter((o) => o.orderStatus === statusFilter);
    }

    setFilteredOrders(data);
    setCurrentPage(1);
  };

  const lastIndex = currentPage * itemsPerPage;
  const firstIndex = lastIndex - itemsPerPage;
  const paginatedOrders = filteredOrders.slice(firstIndex, lastIndex);
  const totalPages = Math.ceil(filteredOrders.length / itemsPerPage);

  return (
    <>
      <Header />

      <div className="order-history-container">
        <div className="continue-shopping" onClick={() => navigate("/home")}>
          <FaArrowLeft /> Shopping Continue
        </div>

        <h2>My Successful Orders</h2>

        {/* Filters */}
        <div className="filters-wrapper">
          <input
            type="text"
            placeholder="Search by Order ID / Payment Method"
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            className="search-input"
          />

          <select
            className="status-dropdown"
            value={statusFilter}
            onChange={(e) => setStatusFilter(e.target.value)}
          >
            <option value="All">All Status</option>
            <option value="Pending">Pending</option>
            <option value="Packed">Packed</option>
            <option value="Shipped">Shipped</option>
            <option value="Delivered">Delivered</option>
          </select>
        </div>

        {/* Card display */}
        <div className="order-card-container">
          {paginatedOrders.length === 0 ? (
            <p>No orders found 😢</p>
          ) : (
            paginatedOrders.map((o) => (
              <div
                key={o.orderId}
                className={`order-card ${
                  selectedOrderId === o.orderId ? "order-card-active" : ""
                }`}
                onClick={() => fetchOrderDetails(o.orderId)}
              >
                <div className="order-card-header">
                  <div>
                    <h3>Order #{o.orderrecptid}</h3>
                    <p className="order-date">
                      {new Date(o.orderedAt).toLocaleString()}
                    </p>
                  </div>

                  <div className="order-status">
                    <span className={`tag ${o.orderStatus.toLowerCase()}`}>
                      {o.orderStatus}
                    </span>
                  </div>
                </div>

                <div className="order-info">
                  <p><b>Amount:</b> ₹{o.amount.toFixed(2)}</p>
                  <p><b>Payment:</b> {o.paymentMethod}</p>
                  <p>
                    <b>Status:</b>{" "}
                    <span
                      style={{
                        color: o.paymentStatus === "Completed" ? "green" : "red",
                      }}
                    >
                      {o.paymentStatus}
                    </span>
                  </p>
                </div>

                {/* Expanded Details */}
                {selectedOrderId === o.orderId && orderDetails && (
                  <div className="order-details-section">
                    <h4>Items</h4>
                    <div className="items-list">
                      {orderDetails.items.map((item, i) => (
                        <div className="item-row" key={i}>
                          <img src={item.imageUrl} alt="" />
                          <div>
                            <p>{item.productName}</p>
                            <small>
                              Qty: {item.quantity} — ₹{item.price}
                            </small>
                          </div>
                        </div>
                      ))}
                    </div>

                    <h4>Status History</h4>
                    <ul className="status-history">
                      {orderDetails.statusHistory.map((s, i) => (
                        <li key={i}>
                          {s.status} — {new Date(s.updatedAt).toLocaleString()}
                        </li>
                      ))}
                    </ul>
                  </div>
                )}
              </div>
            ))
          )}
        </div>

        {/* Pagination */}
        {totalPages > 1 && (
          <div className="pagination">
            <button disabled={currentPage === 1} onClick={() => setCurrentPage((p) => p - 1)}>
              ⬅ Prev
            </button>

            <span>
              Page {currentPage} of {totalPages}
            </span>

            <button
              disabled={currentPage === totalPages}
              onClick={() => setCurrentPage((p) => p + 1)}
            >
              Next ➡
            </button>
          </div>
        )}
      </div>

      <Footer />
    </>
  );
}

export default OrderHistoryPage;

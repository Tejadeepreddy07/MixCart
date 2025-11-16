import React, { useEffect, useState, useMemo } from "react";
import AdminHeader from "./AdminHeader";
import AdminFooter from "./AdminFooter";
import OrderModal from "./OrderModal";
import axios from "axios";
import { FaArrowLeft } from "react-icons/fa";
import "../assets/admin-orders.css";

const PAGE_SIZE = 6;        // items per page
const AUTO_DELIVER_DELAY = 30000; // 30 seconds for demo (ms) - change as needed

export default function AdminOrders() {
  const [orders, setOrders] = useState([]);        // full list from server
  const [loading, setLoading] = useState(false);
  const [query, setQuery] = useState("");
  const [statusFilter, setStatusFilter] = useState("");
  const [page, setPage] = useState(1);
  const [selectedOrder, setSelectedOrder] = useState(null);
  const [modalOpen, setModalOpen] = useState(false);

  useEffect(() => {
    fetchOrders();
  }, []);

  const fetchOrders = async () => {
    setLoading(true);
    try {
      const res = await axios.get("http://localhost:9090/admin/order/all", { withCredentials: true });
      // assume res.data is array of AdminOrderList objects
      setOrders(res.data || []);
    } catch (err) {
      console.error("Failed to fetch orders", err);
    } finally {
      setLoading(false);
    }
  };

  // search + filter (memoized)
  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    return orders.filter((o) => {
      if (statusFilter && o.orderstatusHistory?.status !== statusFilter) return false;
      if (!q) return true;
      // check orderId, userName, payment.orderrecptid
      if (String(o.orderId).includes(q)) return true;
      if ((o.userName || "").toLowerCase().includes(q)) return true;
      if ((o.payment?.orderrecptid || "").toLowerCase().includes(q)) return true;
      return false;
    });
  }, [orders, query, statusFilter]);

  // pagination
  const totalPages = Math.max(1, Math.ceil(filtered.length / PAGE_SIZE));
  const pageItems = filtered.slice((page-1)*PAGE_SIZE, page*PAGE_SIZE);

  // update status API call
  const updateStatus = async (orderId, newStatus, auto = false) => {
    try {
      await axios.put(`http://localhost:9090/admin/order/status/${orderId}`, null, {
        params: { status: newStatus },
        withCredentials: true
      });
      // optimistic UI update
      setOrders((prev) => prev.map(o => {
        if (o.orderId === orderId) {
          const newHistory = { status: newStatus, updatedAt: new Date().toISOString() };
          return { ...o, orderstatusHistory: newHistory };
        }
        return o;
      }));
      // If admin sets to SHIPPED (and this isn't an auto-trigger), schedule automatic DELIVERED
      if (!auto && newStatus === "Shipped") {
        setTimeout(() => {
          // double-check current status before auto-update
          const cur = orders.find(o => o.orderId === orderId);
          if (!cur || cur.orderstatusHistory?.status === "Shipped" || cur.orderstatusHistory?.status === "OUT_FOR_DELIVERY") {
            updateStatus(orderId, "Delivered", true).catch(e => console.error(e));
          }
        }, AUTO_DELIVER_DELAY);
      }
    } catch (err) {
      console.error("Failed to update status", err);
      alert("Failed to update status");
    }
  };

  const openModal = (order) => {
    setSelectedOrder(order);
    setModalOpen(true);
  };

  return (
    <div className="admin-orders-page">
      <AdminHeader />

<div className="continue-shopping" onClick={() => window.history.back()} style={{marginTop:"20px"}}>
                    <FaArrowLeft /> Go Back
                  </div>
      <main className="container">
        <h3 className="page-title">Orders</h3>

        {/* Controls */}
        <div className="controls">
          <div className="left">
            <input
              type="search"
              placeholder="Search by order id, customer or receipt..."
              value={query}
              onChange={(e) => { setQuery(e.target.value); setPage(1); }}
            />
            <select value={statusFilter} onChange={(e) => { setStatusFilter(e.target.value); setPage(1); }}>
              <option value="">All statuses</option>
              <option value="Pending">PENDING</option>
              <option value="Processing">PROCESSING</option>
              <option value="Shipped">SHIPPED</option>
              <option value="Delivered">DELIVERED</option>
              <option value="Cancelled">CANCELLED</option>
            </select>
          </div>

          <div className="right">
            <button className="btn-refresh" onClick={fetchOrders}>Refresh</button>
          </div>
        </div>

        {/* Order list */}
        {loading ? <p>Loading…</p> : (
          <>
            <div className="orders-grid">
              {pageItems.map((o) => (
                <div className="order-card" key={o.orderId}>
                  <div className="order-top">
                    <div>
                      <div className="order-id">Order #{o.orderId}</div>
                      <div className="customer">{o.userName}</div>
                    </div>
                    <div className="amount">₹{o.payment?.amount?.toFixed?.(2) ?? o.payment?.amount}</div>
                  </div>

                  <div className="status-row">
                    <StatusBadge status={o.orderstatusHistory?.status} />
                    <small className="status-time">{formatDate(o.orderstatusHistory?.updatedAt)}</small>
                  </div>

                  {/* <div className="timeline-row">
                    <StatusTimeline current={o.orderstatusHistory?.status} />
                  </div> */}

                  <div className="items-preview">
                    {o.items?.slice(0,2).map((it, idx) => (
                      <div className="item" key={idx}>
                        <img src={it.imageUrl} alt={it.productName} />
                        <div className="meta">
                          <div className="name">{it.productName}</div>
                          <div className="qty">x{it.quantity}</div>
                        </div>
                      </div>
                    ))}
                    {o.items?.length > 2 && <div className="more">+{o.items.length-2} more</div>}
                  </div>

                  <div className="card-actions">
                    <button className="btn-primary" onClick={() => openModal(o)}>Details</button>

                    <select
                      className="status-select"
                      value={o.orderstatusHistory?.status || ""}
                      onChange={(e) => updateStatus(o.orderId, e.target.value)}
                    >
                      <option value="">Change status</option>
                      <option value="Pending">PENDING</option>
                      <option value="Processing">PROCESSING</option>
                      <option value="Shipped">SHIPPED</option>
                      <option value="Delivered">DELIVERED</option>
                      <option value="Cancelled">CANCELLED</option>
                    </select>
                  </div>
                </div>
              ))}
            </div>

            {/* Pagination */}
            <div className="pagination-row">
              <button disabled={page<=1} onClick={()=>setPage(p=>p-1)}>Prev</button>
              <span>Page {page} / {totalPages}</span>
              <button disabled={page>=totalPages} onClick={()=>setPage(p=>p+1)}>Next</button>
            </div>
          </>
        )}
      </main>

      <AdminFooter />

      {modalOpen && selectedOrder && (
        <OrderModal order={selectedOrder} onClose={() => setModalOpen(false)} onStatusChange={updateStatus} />
      )}
    </div>
  );
}

/* ---------- small helpers & subcomponents ---------- */

function formatDate(iso) {
  if (!iso) return "";
  const d = new Date(iso);
  return d.toLocaleString();
}

function StatusBadge({ status }) {
  const map = {
    PENDING: ["#ffcc00","Pending"],
    PROCESSING: ["#007bff","Processing"],
    SHIPPED: ["#ff7a00","Shipped"],
    DELIVERED: ["#16a34a","Delivered"],
    CANCELLED: ["#ef4444","Cancelled"]
  };
  const [bg, label] = map[status] || ["#6b7280", status || "UNKNOWN"];
  return <span className="status-badge" style={{ background: bg }}>{label}</span>;
}

function StatusTimeline({ current }) {
  const steps = ["PENDING","PROCESSING","SHIPPED","DELIVERED"];
  return (
    <div className="timeline">
      {steps.map((s, i) => {
        const active = statusOrder(s) <= statusOrder(current);
        return (
          <div key={s} className={`step ${active ? "active" : ""}`}>
            <div className="dot" />
            <div className="label">{s}</div>
            {i < steps.length - 1 && <div className={`line ${active ? "active" : ""}`} />}
          </div>
        );
      })}
    </div>
  );
}
function statusOrder(s) {
  if (!s) return 0;
  const o = { PENDING:1, PROCESSING:2, SHIPPED:3, DELIVERED:4, CANCELLED:5 };
  return o[s] || 0;
}

import React from "react";
import "../assets/admin-orders.css";

export default function OrderModal({ order, onClose, onStatusChange }) {
  const payment = order.payment || {};
  return (
    <div className="modal-backdrop" onClick={onClose}>
      <div className="modal-card" onClick={(e)=>e.stopPropagation()}>
        <div className="modal-header">
          <h4>Order #{order.orderId}</h4>
          <button className="btn-close" onClick={onClose}>×</button>
        </div>

        <div className="modal-body">
          <div className="two-col">
            <div>
              <p><strong>Customer:</strong> {order.userName}</p>
              <p><strong>Receipt:</strong> {payment.orderrecptid}</p>
              <p><strong>Amount:</strong> ₹{payment.amount}</p>
              <p><strong>Payment status:</strong> {payment.paymentStatus}</p>
              <p><strong>Order placed:</strong> {new Date(payment.orderedAt).toLocaleString()}</p>
            </div>

            <div>
              <p><strong>Current status:</strong> {order.orderstatusHistory?.status}</p>
              <select onChange={(e)=>onStatusChange(order.orderId, e.target.value)} defaultValue="">
                <option value="">Change status</option>
                <option value="Pending">Pending</option>
                <option value="Processing">Processing</option>
                <option value="Shipped">Shipped</option>
                <option value="Delivered">Delivered</option>
                <option value="Cancelled">Cancelled</option>
              </select>
            </div>
          </div>

          <hr />

          <h5>Items</h5>
          <div className="items-list">
            {order.items.map((it, idx) => (
              <div className="item-row" key={idx}>
                <img src={it.imageUrl} width="72" height="72" alt={it.productName} />
                <div>
                  <div className="item-name">{it.productName}</div>
                  <div>Qty: {it.quantity} × ₹{it.price}</div>
                </div>
              </div>
            ))}
          </div>

          <hr />
          <h5>Status Timeline</h5>
          <div style={{marginTop:8}}>
            <div><strong>{order.orderstatusHistory?.status}</strong> — {new Date(order.orderstatusHistory?.updatedAt).toLocaleString()}</div>
            {/* If you store historic events, iterate here */}
          </div>

        </div>

        <div className="modal-footer">
          <button className="btn-secondary" onClick={onClose}>Close</button>
        </div>
      </div>
    </div>
  );
}

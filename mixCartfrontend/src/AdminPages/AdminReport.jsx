import { useEffect, useState } from "react";
import axios from "axios";
import {
  BarChart, Bar, XAxis, YAxis, Tooltip, ResponsiveContainer, CartesianGrid
} from "recharts";
import Header from "../components/Header";
import Footer from "../components/Footer";
import AdminHeader from "./AdminHeader";
import AdminFooter from "./AdminFooter";
import { FaArrowLeft } from "react-icons/fa";

const API_URL = "http://localhost:9090/admin/report";

export default function AdminReport() {
  const [year, setYear] = useState(new Date().getFullYear());
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);

  const fetchReport = async () => {
    setLoading(true);
    try {
      const res = await axios.get(`${API_URL}?year=${year}`, {
        withCredentials: true,
      });
      setData(res.data);
    } catch (err) {
      console.error("Error fetching report", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchReport();
  }, [year]);

  const handleLogout = () => {
    localStorage.removeItem("adminToken");
    window.location.href = "/admin/login";
  };

  if (loading) return <h3 className="text-center mt-5">Loading Dashboard...</h3>;

  return (
    <div className="admin-orders-page">

      <AdminHeader/>

    <div className="continue-shopping" onClick={() => window.history.back()} style={{marginTop:"20px"}}>
                        <FaArrowLeft /> Go Back
                      </div>
      <div className="container py-4">

        {/* YEAR FILTER */}
        <div className="d-flex justify-content-end mb-3">
          <select
            className="form-select w-auto"
            value={year}
            onChange={(e) => setYear(e.target.value)}
          >
            {Array.from({ length: 5 }, (_, i) => {
              const y = 2023 + i;
              return (
                <option key={y} value={y}>
                  {y}
                </option>
              );
            })}
          </select>
        </div>

        
        {/* MONTHLY REVENUE CHART */}
        <div className="card mt-5 shadow p-4">
          <h4 className="mb-3">Monthly Revenue</h4>

          <ResponsiveContainer width="100%" height={300}>
            <BarChart data={data.monthly}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="month" />
              <YAxis />
              <Tooltip />
              <Bar dataKey="revenue" fill="#0d6efd" />
            </BarChart>
          </ResponsiveContainer>
        </div>
      </div>

    <AdminFooter/>
    </div>
  );
}

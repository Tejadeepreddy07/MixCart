import { Route, Routes } from "react-router-dom";
import Login from "./Login";
import RegisterPage from "./registration";
import Home from "./Home";
import CartPage from "../components/CartPage";
import OrderHistoryPage from "../components/OrderHistoryPage";
import ProfilePage from "../components/ProfilePage";
import ResetPassword from "../components/RestPassword";
import UpdateProfile from "../components/UpdateProfile";
import AdminUsers from "../AdminPages/AdminUsers";
import Adminhome from "./Adminhome";
import AdminProducts from "../AdminPages/AdminProducts";
import AdminProductsAll from "../AdminPages/AdminProductsAll";
import AdminProductAdd from "../AdminPages/AdminProductAdd";
import AdminProductUpdate from "../AdminPages/AdminProductUpdate";
import AdminOrders from "../AdminPages/AdminOrders";
import AdminReport from "../AdminPages/AdminReport";

import ProtectedRoute from "./ProtectedRoute";
import AdminRoute from "./AdminRoute";

function AppRoutes() {
    return (
        <Routes>
            {/* Public Routes */}
            <Route path="/" element={<Login />} />
            <Route path="/register" element={<RegisterPage />} />

            {/* Protected (Customer) Routes */}
            <Route path="/home" element={
                <ProtectedRoute><Home /></ProtectedRoute>
            } />

            <Route path="/cart" element={
                <ProtectedRoute><CartPage /></ProtectedRoute>
            } />

            <Route path="/order" element={
                <ProtectedRoute><OrderHistoryPage /></ProtectedRoute>
            } />

            <Route path="/profile" element={
                <ProtectedRoute><ProfilePage /></ProtectedRoute>
            } />

            <Route path="/reset-password" element={
                <ProtectedRoute><ResetPassword /></ProtectedRoute>
            } />

            <Route path="/update-profile" element={
                <ProtectedRoute><UpdateProfile /></ProtectedRoute>
            } />

            {/* Admin Routes */}
            <Route path="/adminhome" element={
                <AdminRoute><Adminhome /></AdminRoute>
            } />

            <Route path="/admin-user" element={
                <AdminRoute><AdminUsers /></AdminRoute>
            } />

            <Route path="/admin-products" element={
                <AdminRoute><AdminProducts /></AdminRoute>
            } />

            <Route path="/admin-products-all" element={
                <AdminRoute><AdminProductsAll /></AdminRoute>
            } />

            <Route path="/admin-products-add" element={
                <AdminRoute><AdminProductAdd /></AdminRoute>
            } />

            <Route path="/admin-products-update" element={
                <AdminRoute><AdminProductUpdate /></AdminRoute>
            } />

            <Route path="/admin-order" element={
                <AdminRoute><AdminOrders /></AdminRoute>
            } />

            <Route path="/admin-report" element={
                <AdminRoute><AdminReport /></AdminRoute>
            } />
        </Routes>
    );
}

export default AppRoutes;

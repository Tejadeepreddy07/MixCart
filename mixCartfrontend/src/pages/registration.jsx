import React, { useState } from "react";

import "../css/RegisterPage.css";
// import "../css/AuthPage.css"; // default

export default function RegisterPage() {


    const [name, setname] = useState("");
    const [address, setaddress] = useState("");
    const [contactNumber, setcontactNumber] = useState("");
    const [email, setemail] = useState("");
    const [password, setpassword] = useState("");

    const [message, setMessage] = useState(null);
    const [loading, setLoading] = useState(false);
    // const [darkMode, setDarkMode] = useState(false);

    // const toggleTheme = () => setDarkMode(!darkMode);

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        setMessage(null);

        try {
            const res = await fetch("http://localhost:9090/api/users/register", {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ name, address, contactNumber, email, password }),
            });
            const data = await res.json();
            if (res.ok) {
                setMessage("Registration successful!");
                window.location.href='/'
                // navigator
                console.log(res.data);
            } else {
                throw new Error("data.error || 'Registration failed'");
            }
        } catch (err) {
            setMessage("Registration failed. Try again.");
            console.error(err);
        }

        setLoading(false);
    };

    return (
        <div className="register-bg d-flex align-items-center justify-content-center">
            <div className="register-card shadow-lg p-4 rounded-4">
                {/* <div className="text-end mb-3">
          <button
            className="btn btn-sm btn-outline-secondary"
            onClick={toggleTheme}
          >
            {darkMode ? "☀️ Light Mode" : "🌙 Dark Mode"}
          </button>
        </div> */}
                <h3 className="text-center text-primary mb-3 fw-bold">Create Account</h3>
                <form onSubmit={handleSubmit}>
                    <div className="mb-3">
                        <label className="form-label fw-semibold">Full Name</label>
                        <input type="text" name="name" className="form-control" value={name} onChange={e => setname(e.target.value)} placeholder="Enter your name"
                            required
                        />
                    </div>

                    <div className="mb-3">
                        <label className="form-label fw-semibold">Address</label>
                        <input type="text" name="address" className="form-control" value={address} onChange={e => setaddress(e.target.value)} placeholder="Enter your address"
                        />
                    </div>

                    <div className="mb-3">
                        <label className="form-label fw-semibold">Contact Number</label>
                        <input type="text" name="contactNumber" className="form-control" value={contactNumber} onChange={e => setcontactNumber(e.target.value)} placeholder="9876543210" required
                        />
                    </div>

                    <div className="mb-3">
                        <label className="form-label fw-semibold">Email</label>
                        <input type="email" name="email" className="form-control" value={email} onChange={e => setemail(e.target.value)} placeholder="Enter your email" required
                        />
                    </div>

                    <div className="mb-3">
                        <label className="form-label fw-semibold">Password</label>
                        <input type="password" name="password" className="form-control" value={password} onChange={e => setpassword(e.target.value)} placeholder="Enter password" required
                        />
                    </div>

                    <button
                        type="submit"
                        className="btn btn-primary w-100 fw-semibold"
                        disabled={loading}
                    >
                        {loading ? "Registering..." : "Register"}
                    </button>
                </form>

                {message && (
                    <p className="text-center mt-3 fw-semibold text-secondary">{message}</p>
                )}
                <p className="form-footer">
                    Already a user?{' '}
                    <a href="/" className="form-link">Log in here</a>
                </p>
            </div>
        </div>
    )
}

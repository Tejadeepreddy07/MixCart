import { useState } from "react";
import { useNavigate } from "react-router-dom";


function Login() {
   
       const [email, setemail] = useState("");
       const [password, setpassword] = useState("");
   
       const [message, setMessage] = useState(null);
       const [loading, setLoading] = useState(false);
       const [username, setUsername] = useState('Guest');
        const navigator=useNavigate();
   
       const handleSubmit = async (e) => {
           e.preventDefault();
           setLoading(true);
           setMessage(null);
   
           try {
               const res = await fetch("http://localhost:9090/api/auth/login", {
                   method: 'POST',
                   headers: {
                       'Content-Type': 'application/json',
                   },
                   credentials:'include',
                   body: JSON.stringify({ email, password }),
               });
               const data = await res.json();
               if (res.ok) {
                //    setMessage("Registration successful!");
                   // window.location.href='/login'
                   console.log("User Login",data);
                    localStorage.setItem("username", data.user.name);
                    localStorage.setItem("role", data.user.role);
                   if(data.user.role==='Customer'){
                    console.log(data.user.name)
                    setUsername(data.user.name)
                    localStorage.setItem("username", data.user.name);

                    navigator('/home' ,{ state: { username: data.user.name} })
                   }
                   else if(data.user.role==='Admin'){
                        navigator('/adminhome')
                   }
                   else{
                    throw new Error(data.message);
                    // navigator("/")
                   }
               } else {
                   throw new Error(data.message || "'Login failed'");
                //    navigator("/")
               }
           } catch (err) {
               setMessage("Login failed. Try again.");
               console.log(err);
               navigator("/")
           }
   
           setLoading(false);
       };
   
       return (
           <div className="register-bg d-flex align-items-center justify-content-center">
               <div className="register-card shadow-lg p-4 rounded-4">
                   <h3 className="text-center text-primary mb-3 fw-bold">Login</h3>
                   <form onSubmit={handleSubmit}>
                       <div className="mb-3">
                           <label className="form-label fw-semibold">Email</label>
                           <input type="email" name="email" className="form-control" value={email} onChange={e => setemail(e.target.value)} placeholder="Enter your email" required/>
                       </div>
                       <div className="mb-3">
                           <label className="form-label fw-semibold">Password</label>
                           <input type="password" name="password" className="form-control" value={password} onChange={e => setpassword(e.target.value)} placeholder="Enter password" required/>
                       </div>
   
                       <button type="submit" className="btn btn-primary w-100 fw-semibold" disabled={loading}>
                           {loading ? "Sign In..." : "Sign In"}
                       </button>
                   </form>
   
                   {message && (
                       <p className="text-center mt-3 fw-semibold text-secondary">{message}</p>
                   )}
                   <p className="form-footer">
                       New user?{' '}
                       <a href="/register" className="form-link">Sign up here</a>
                   </p>
               </div>
           </div>
       )
}

export default Login;
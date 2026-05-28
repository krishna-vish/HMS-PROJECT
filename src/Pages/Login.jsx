import "./Login.css";
import { useState } from "react";
import { login } from "../api/authService";
import { useNavigate, Link } from "react-router-dom";
import Workspace from "./WorkSpace";

export default function Login() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleLogin = async (e) => {
  e.preventDefault();
 
  try {
    const res = await login(username, password);
    console.log("LOGIN RESPONSE =>", res);

    localStorage.setItem("token", res.token);
    localStorage.setItem("role", res.role);

    let role = (res.role || "").replace(/^ROLE_/i, "").toUpperCase();
    console.log("ROLE NORMALIZED =>", role);

    if (role === "PATIENT") {
      navigate("/Workspace", { replace: true });
    } else if (role === "DOCTOR") {
      navigate("/Workspace", { replace: true });
    } else if (role === "ADMIN") {
      navigate("/Workspace", { replace: true });
    } else {
      navigate("/", { replace: true });
    }
  } catch (error) {
    console.error(error);
    alert("Invalid credentials");
  }
};

  return (
    
   

    <div className="login-container">
      <h2>Login</h2>

      <form onSubmit={handleLogin}>
        <input
          className="login-input"
          type="text"
          placeholder="Username"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
        />

        <input
          className="login-input"
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />

        <button className="login-btn" type="submit">
          Login
        </button>
      </form>

      <div className="register-link">
        Don't have an account? <Link to="/register">Register</Link>
      </div>
    </div>
    
  );
}
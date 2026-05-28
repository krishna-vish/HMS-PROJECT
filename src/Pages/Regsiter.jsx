import { useState } from "react";
import { registerUser } from "../api/authService";
import { Link, useNavigate } from "react-router-dom";
import "./Login.css";


export default function Register() {
  const [form, setForm] = useState({ username: "", password: "", role: "PATIENT" });
  const navigate = useNavigate();

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const submit = async (e) => {
    e.preventDefault();
    try {
      await registerUser(form);
      alert("Registered! Please login.");
      navigate("/login");
    } catch (err) {
      alert(err?.response?.data || "Registration failed");
    }
  };

  return (
    <div style={{maxWidth: 360, margin: "60px auto"}}>
      <h2>Register</h2>
      <form onSubmit={submit}>
        <input style={{display:'block', width:'100%', marginBottom:8}}
          name="username" placeholder="Username" onChange={handleChange} />
        <input style={{display:'block', width:'100%', marginBottom:8}}
          type="password" name="password" placeholder="Password" onChange={handleChange} />
        <select style={{display:'block', width:'100%', marginBottom:8}}
          name="role" value={form.role} onChange={handleChange}>
          <option value="PATIENT">Patient</option>
          <option value="DOCTOR">Doctor</option>
          <option value="ADMIN">Admin</option>
        </select>
        <button type="submit">Register</button>
      </form>
      <p style={{marginTop:12}}>Already have an account? <Link to="/login">Login</Link></p>
    </div>
  );
}
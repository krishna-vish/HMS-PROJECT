import React, { useState, useEffect } from "react";
import api from "../api/axiosconfig.jsx";

export default function RegisterPatient() {
  const [patient, setPatient] = useState({
    name: "",
    email: "",
    phone: ""
  });

  const [patients, setPatients] = useState([]);

  const handleChange = (e) => {
    setPatient({ ...patient, [e.target.name]: e.target.value });
  };

  const registerPatient = async () => {
    try {
      await api.post("/patients", patient); 
      alert("Patient Registered Successfully!");

      setPatient({ name: "", email: "", phone: "" });

      loadPatients();
    } catch (error) {
      console.error("Error registering patient:", error);
    }
  };

  const loadPatients = async () => {
    try {
      const res = await api.get("/patients/mine");
      console.log("Load Patients Response:", res.data);

      setPatients(res.data.content || []);  
    } catch (error) {
      console.error("Error loading patients:", error);
    }
  };

  useEffect(() => {
    loadPatients();
  }, []);

  return (
    <div style={{ maxWidth: "600px", margin: "0 auto" }}>
      

      <div className="card">
        <input
          name="name"
          placeholder="Name"
          value={patient.name}
          onChange={handleChange}
        />
        <input
          name="email"
          placeholder="Email"
          value={patient.email}
          onChange={handleChange}
        />
        <input
          name="phone"
          placeholder="Phone"
          value={patient.phone}
          onChange={handleChange}
        />

        <button onClick={registerPatient}>Register</button>
      </div>

      <hr />

      <h2>Patients List</h2>

      {patients.length === 0 && <p>No patients registered yet.</p>}

      {patients.map((p) => (
        <div key={p.id} className="patient-card">
          <strong>{p.name}</strong> — {p.email} — {p.phone}
        </div>
      ))}
    </div>
  );
}
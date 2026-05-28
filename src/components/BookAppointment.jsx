import React, { useEffect, useState } from "react";
import api from "../api/axiosconfig.jsx";

function BookAppointment() {
  const [patients, setPatients] = useState([]);
  const [doctors, setDoctors] = useState([]);
  const [loading, setLoading] = useState({ patients: false, doctors: false });
  const [error, setError] = useState(null);

  const [appointment, setAppointment] = useState({
    patientId: "",        
    doctorId: "",
    appointmentDate: "",
    reason: "",
  });

  useEffect(() => {
    loadPatients();
    loadDoctors();
  }, []);

  


  const loadPatients = async () => {
    try {
      setLoading((s) => ({ ...s, patients: true }));
      const res = await api.get(`/patients/mine`);
      setPatients(res.data.content || []);
    } catch (e) {
      //setError("Failed to load patients");
      console.error(e);
    } finally {
      setLoading((s) => ({ ...s, patients: false }));
    }
  };

  const loadDoctors = async () => {
    try {
      setLoading((s) => ({ ...s, doctors: true }));
      const res = await api.get("/doctors");
      setDoctors(res.data || []);
    } catch (e) {
      setError("Failed to load doctors");
      console.error(e);
    } finally {
      setLoading((s) => ({ ...s, doctors: false }));
    }
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setAppointment((a) => ({ ...a, [name]: value }));
  };

  const bookAppointment = async () => {
    try {
      
      if (!appointment.patientId || !appointment.doctorId || !appointment.appointmentDate) {
        alert("Please select patient, doctor and date.");
        return;
      }

      await api.post(
        "/appointments",
        {
          patientId: Number(appointment.patientId), 
          doctorId: Number(appointment.doctorId),
          appointmentDate: appointment.appointmentDate, 
          reason: appointment.reason?.trim() ?? "",
        },
        { headers: { "Content-Type": "application/json" } }
      );

      alert("Appointment Booked!");
      setAppointment({ patientId: "", doctorId: "", appointmentDate: "", reason: "" });
    } catch (error) {
      if (error.response) {
        console.error("Status:", error.response.status);
        console.error("Data:", error.response.data);
        alert(
          `Booking failed: ${
            typeof error.response.data === "string"
              ? error.response.data
              : JSON.stringify(error.response.data)
          }`
        );
      } else {
        console.error(error);
        alert("Booking failed. Check console for details.");
      }
    }
  };

  return (
    <div className="card">
      <label style={{ fontSize: 17, color: "black" }}>Patient</label>
      <select
        name="patientId"
        value={appointment.patientId}
        onChange={handleChange}
        disabled={loading.patients}
      >
        <option value="">{loading.patients ? "Loading patients…" : "Select Patient"}</option>
        {patients.map((p) => (
          <option key={p.id} value={p.id}>
          
            {p.name ?? `Patient #${p.id}`}
            {p.email ? ` — ${p.email}` : ""}
            {p.phone ? ` — ${p.phone}` : ""}
          </option>
        ))}
      </select>

      <label style={{fontSize: 17, color: "black" }}>Doctor</label>
      <select
        name="doctorId"
        value={appointment.doctorId}
        onChange={handleChange}
        disabled={loading.doctors}
      >
        <option value="">{loading.doctors ? "Loading doctors…" : "Select Doctor"}</option>
        {doctors.map((d) => (
          <option key={d.id} value={d.id}>
            {d.name} {d.specialization ? `- ${d.specialization}` : ""}
          </option>
        ))}
      </select>

      <label style={{ fontSize: 17, color: "black" }}>Date</label>
      <input
        type="date"
        name="appointmentDate"
        value={appointment.appointmentDate}
        onChange={handleChange}
      />

  
      <label style={{ fontSize: 17, color: "black"}}>Reason (optional)</label>
      <input
        type="text"
        name="reason"
        value={appointment.reason}
        onChange={handleChange}
        placeholder="Reason / Notes"
      />

      <button
        onClick={bookAppointment}
        disabled={!appointment.patientId || !appointment.doctorId || !appointment.appointmentDate}
      >
        Book
      </button>

      {error && <p style={{ color: "crimson", marginTop: 8 }}>{error}</p>}
    </div>
  );
}

export default BookAppointment;
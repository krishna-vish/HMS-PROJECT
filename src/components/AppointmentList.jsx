import { useEffect, useMemo, useState } from "react";
import api from "../api/axiosconfig.jsx";

export default function AllAppointments() {
  const [appointments, setAppointments] = useState([]);
  const [loading, setLoading] = useState(false);
  const [q, setQ] = useState("");
  const [deletingId, setDeletingId] = useState(null);
  const [error, setError] = useState("");

  function getRole() {
    let role = localStorage.getItem("role") || "";
    return role.replace("ROLE_", "").toUpperCase();
  }
  const role = getRole();

  function getToken() {
    return localStorage.getItem("token") || "";
  }

  const fetchAll = async () => {
    try {
      setLoading(true);
      setError("");

      const endpoint = role === "DOCTOR" ? "/appointments/mine" : "/appointments";

      const res = await api.get(endpoint, {
        headers: { Authorization: `Bearer ${getToken()}` },
      });

      const data = Array.isArray(res.data) ? res.data : (res.data?.content || []);
      setAppointments(Array.isArray(data) ? data : []);
    } catch (err) {
      console.error("Failed to fetch appointments:", err.response?.data || err.message);
      setError(
        err.response?.data?.message ||
        err.response?.data?.error ||
        "Failed to load appointments"
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchAll();
  }, []);

  const formatDate = (d) => {
    if (!d) return "-";
    if (typeof d === "string" && /^\d{4}-\d{2}-\d{2}$/.test(d)) return d;
    if (typeof d === "string" && d.includes("T")) return d.split("T")[0];
    const date = d instanceof Date ? d : new Date(d);
    if (!Number.isNaN(date.getTime())) {
      const yyyy = date.getFullYear();
      const mm = String(date.getMonth() + 1).padStart(2, "0");
      const dd = String(date.getDate()).padStart(2, "0");
      return `${yyyy}-${mm}-${dd}`;
    }
    return typeof d === "string" ? d : "-";
  };

  const filtered = useMemo(() => {
    const term = q.trim().toLowerCase();
    if (!term) return appointments;

    return appointments.filter((a) => {
      const patientName = a.patientName ?? a.patient?.name ?? "";
      const doctorName = a.doctorName ?? a.doctor?.name ?? "";
      const specialization =
        a.doctorSpecialization ??
        a.specialization ??
        a.doctor?.specialization ??
        "";

      return `${patientName} ${doctorName} ${specialization}`.toLowerCase().includes(term);
    });
  }, [appointments, q]);

  const handleDelete = async (id) => {
    if (role !== "ADMIN") {
      alert("You are not authorized to delete appointments.");
      return;
    }
    const ok = window.confirm("Are you sure you want to delete this appointment?");
    if (!ok) return;

    const prev = appointments;
    setDeletingId(id);
    setAppointments((list) => list.filter((x) => x.id !== id));

    try {
      await api.delete(`/appointments/${id}`, {
        headers: { Authorization: `Bearer ${getToken()}` },
      });
    } catch (err) {
      console.error("Delete failed:", err.response?.data || err.message);
      alert(err.response?.data?.message || "Failed to delete appointment");
      setAppointments(prev);
    } finally {
      setDeletingId(null);
    }
  };

  return (
    <div className="card" style={{ padding: 16 }}>
      <input
        type="text"
        placeholder="Search by patient, doctor or specialization"
        value={q}
        onChange={(e) => setQ(e.target.value)}
        style={{ marginBottom: 12 }}
      />

      {loading && <p>Loading…</p>}
      {!loading && error && (
        <p style={{ color: "#c00", margin: "8px 0 12px" }}>{error}</p>
      )}
      {!loading && !error && filtered.length === 0 && (
        <p>
          {role === "DOCTOR"
            ? "No appointments for you yet."
            : "No appointments found."}
        </p>
      )}

      <ul style={{ listStyle: "none", paddingLeft: 0 }}>
        {filtered.map((a) => {
          const patientName =
            a.patientName ?? a.patient?.name ?? (a.patient?.id ? `Patient#${a.patient.id}` : "Patient");
          const doctorName =
            a.doctorName ?? a.doctor?.name ?? (a.doctor?.id ? `Doctor#${a.doctor.id}` : "Doctor");
            
const patientEmail =
    a.patientEmail ?? a.patient?.email ?? (a.patient?.id ? `#${a.patient.id}` : "Patient");

          const doctorSpec =
            a.doctorSpecialization ??
            a.specialization ??
            a.doctor?.specialization ??
            "";

            
          return (
            <li
              key={a.id}
              style={{
                display: "flex",
                alignItems: "center",
                gap: 12,
                padding: "8px 0",
                borderBottom: "1px solid #eee",
              }}
            >

              
              <div style={{ flex: 1 }}>
                <strong>{patientName}</strong>
                {" → "}
               <strong>{patientEmail}</strong>
                {" "}
                on {formatDate(a.appointmentDate)}
              </div>

              {role === "ADMIN" && (
                <button
                  onClick={() => handleDelete(a.id)}
                  disabled={deletingId === a.id}
                  style={{
                    background: deletingId === a.id ? "#ccc" : "#e53935",
                    color: "#fff",
                    border: "none",
                    padding: "6px 10px",
                    borderRadius: 6,
                    cursor: deletingId === a.id ? "not-allowed" : "pointer",
                  }}
                  title="Delete appointment"
                >
                  {deletingId === a.id ? "Deleting…" : "Delete"}
                </button>
              )}
            </li>
          );
        })}
      </ul>
    </div>
  );
}
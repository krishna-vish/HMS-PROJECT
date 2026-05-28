import React, { useEffect, useMemo, useState } from "react";
import api from "../api/axiosconfig";
import DoctorForm from "../Pages/DoctorForm";

export default function AddDoctor() {
  const [doctors, setDoctors] = useState([]);
  const [loading, setLoading] = useState(false);
  const [formOpen, setFormOpen] = useState(false);
  const [formLoading, setFormLoading] = useState(false);
  const [editing, setEditing] = useState(null);
  const [query, setQuery] = useState("");

  const filtered = useMemo(() => {
    const q = query.trim().toLowerCase();
    if (!q) return doctors;
    return doctors.filter((d) =>
      [d.name, d.specialization, d.phone, d.email]
        .filter(Boolean)
        .some((v) => v.toLowerCase().includes(q))
    );
  }, [doctors, query]);

  const loadDoctors = async () => {
    try {
      setLoading(true);
      const res = await api.get("/doctors");
      setDoctors(res.data || []);
    } catch (err) {
      console.error(err);
      alert("Failed to load doctors");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadDoctors();
  }, []);

  const openCreate = () => {
    setEditing(null);
    setFormOpen(true);
  };

  const openEdit = (doctor) => {
    setEditing(doctor);
    setFormOpen(true);
  };

  const handleSave = async (values) => {
    try {
      setFormLoading(true);
      if (editing) {
        const id = editing.id || editing.doctorId; 
        await api.patch(`/doctors/${id}`, values);
        alert("Doctor updated");
      } else {
        await api.post("/doctors", values);
        alert("Doctor created");
      }
      setFormOpen(false);
      setEditing(null);
      await loadDoctors();
    } catch (err) {
      console.error(err);
      alert(
        err?.response?.data?.message ||
          "Failed to save doctor. Check console for details."
      );
    } finally {
      setFormLoading(false);
    }
  };

  const handleDelete = async (doctor) => {
    const id = Number(doctor.id || doctor.doctorId); 
    if (!id) return alert("Doctor id not found on record");

    if (!confirm(`Delete doctor "${doctor.name}"?`)) return;

    try {
       
      const resposnse =await api.delete(`/doctors/${id}`);
      console.log(resposnse.data);
      setDoctors((prev) => prev.filter((d) => (d.id || d.doctorId) !== id));
      alert("Doctor deleted");
    } catch (err) {
      console.error(err);
      alert("Failed to delete doctor");
    }
  };

  return (
    <div>
      <header style={styles.header}>
        <h2 style={{ margin: 0 }}>Doctor List</h2>

        <div style={{ display: "flex", gap: 8 }}>
          <input
            value={query}
            onChange={(e) => setQuery(e.target.value)}
            placeholder="Search by name, specialization..."
            style={styles.search}
          />
          <button style={styles.primaryBtn} onClick={openCreate}>
            + Add Doctor
          </button>
        </div>
      </header>

      <div style={styles.tableWrap}>
        {loading ? (
          <div style={{ padding: 24 }}>Loading...</div>
        ) : filtered.length === 0 ? (
          <div style={{ padding: 24, color: "#6b7280" }}>No doctors found.</div>
        ) : (
          <table style={styles.table}>
            <thead>
              <tr>
                <th style={styles.th}>#</th>
                <th style={styles.th}>Name</th>
                <th style={styles.th}>Specialization</th>
                <th style={styles.th}>Phone</th>
                <th style={styles.th}>Email</th>
                <th style={styles.th} />
              </tr>
            </thead>
            <tbody>
              {filtered.map((d, idx) => (
                <tr key={d.id || d.doctorId || idx}>
                  <td style={styles.td}>{idx + 1}</td>
                  <td style={styles.td}>{d.name}</td>
                  <td style={styles.td}>{d.specialization}</td>
                  <td style={styles.td}>{d.phone}</td>
                  <td style={styles.td}>{d.email}</td>
                  <td style={{ ...styles.td, textAlign: "right" }}>
                    <button style={styles.secondaryBtn} onClick={() => openEdit(d)}>
                      Edit
                    </button>
                    <button style={styles.dangerBtn} onClick={() => handleDelete(d)}>
                      Delete
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>

      {formOpen && (
        <DoctorForm
          initialData={editing}
          onSubmit={handleSave}
          onCancel={() => {
            setFormOpen(false);
            setEditing(null);
          }}
          loading={formLoading}
        />
      )}
    </div>
  );
}

const styles = {
  header: {
    display: "flex",
    justifyContent: "space-between",
    gap: 12,
    alignItems: "center",
    marginBottom: 12,
  },
  search: {
    padding: "10px 12px",
    border: "1px solid #e5e7eb",
    borderRadius: 8,
    minWidth: 260,
  },
  primaryBtn: {
    background: "#0d6efd",
    color: "#fff",
    border: 0,
    padding: "10px 12px",
    borderRadius: 8,
    cursor: "pointer",
  },
  secondaryBtn: {
    background: "#f3f4f6",
    color: "#111827",
    border: 0,
    padding: "8px 10px",
    borderRadius: 8,
    cursor: "pointer",
    marginRight: 8,
  },
  dangerBtn: {
    background: "#ef4444",
    color: "#fff",
    border: 0,
    padding: "8px 10px",
    borderRadius: 8,
    cursor: "pointer",
  },
  tableWrap: {
    background: "#78a2cb",
    border: "1px solid #e5e7eb",
    borderRadius: 10,
    overflow: "hidden",
  },
  table: {
    width: "100%",
    borderCollapse: "collapse",
  },
  th: {
    textAlign: "left",
    padding: "12px 10px",
    background: "#78a2cb",
    borderBottom: "1px solid #e5e7eb",
    fontWeight: 600,
    color: "#111827",
  },
  td: {
    padding: "10px",
    borderBottom: "1px solid #f1f5f9",
    color: "#111827",
    verticalAlign: "top",
  },
};
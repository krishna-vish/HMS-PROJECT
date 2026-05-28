import React, { useEffect, useState } from "react";

export default function DoctorForm({
  initialData = null,
  onSubmit,
  onCancel,
  loading = false,
}) {
  const [values, setValues] = useState({
    name: "",
    specialization: "",
    phone: "",
    email: "",
  });
  const [errors, setErrors] = useState({});

  useEffect(() => {
    if (initialData) {
      setValues({
        name: initialData.name || "",
        specialization: initialData.specialization || "",
        phone: initialData.phone || "",
        email: initialData.email || "",
      });
    }
  }, [initialData]);

  const validate = () => {
    const e = {};
    if (!values.name.trim()) e.name = "Name is required";
    if (!values.specialization.trim()) e.specialization = "Specialization is required";
    if (!values.phone.trim()) e.phone = "Phone is required";
    if (!values.email.trim()) e.email = "Email is required";
    if (values.email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(values.email))
      e.email = "Invalid email";
    setErrors(e);
    return Object.keys(e).length === 0;
  };

  const handleChange = (e) => {
    setValues((prev) => ({ ...prev, [e.target.name]: e.target.value }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (!validate()) return;
    onSubmit(values);
  };

  return (
    <div style={styles.backdrop}>
      <div style={styles.modal}>
        <h3 style={{ marginTop: 0 }}>
          {initialData ? "Edit Doctor" : "Add Doctor"}
        </h3>

        <form onSubmit={handleSubmit} style={{ display: "grid", gap: 10 }}>
          <div>
            <label style={styles.label}>Name</label>
            <input
              name="name"
              value={values.name}
              onChange={handleChange}
              style={styles.input}
              placeholder="Dr. Jane Doe"
            />
            {errors.name && <div style={styles.error}>{errors.name}</div>}
          </div>

          <div>
            <label style={styles.label}>Specialization</label>
            <input
              name="specialization"
              value={values.specialization}
              onChange={handleChange}
              style={styles.input}
              placeholder="Cardiologist"
            />
            {errors.specialization && (
              <div style={styles.error}>{errors.specialization}</div>
            )}
          </div>

          <div>
            <label style={styles.label}>Phone</label>
            <input
              name="phone"
              value={values.phone}
              onChange={handleChange}
              style={styles.input}
              placeholder="+91 98765 43210"
            />
            {errors.phone && <div style={styles.error}>{errors.phone}</div>}
          </div>

          <div>
            <label style={styles.label}>Email</label>
            <input
              name="email"
              value={values.email}
              onChange={handleChange}
              style={styles.input}
              placeholder="doctor@example.com"
            />
            {errors.email && <div style={styles.error}>{errors.email}</div>}
          </div>

          <div style={{ display: "flex", gap: 8, marginTop: 8 }}>
            <button type="submit" style={styles.primaryBtn} disabled={loading}>
              {loading ? "Saving..." : "Save"}
            </button>
            <button type="button" style={styles.secondaryBtn} onClick={onCancel} disabled={loading}>
              Cancel
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

const styles = {
  backdrop: {
    position: "fixed",
    inset: 0,
    background: "rgba(0,0,0,0.35)",
    display: "grid",
    placeItems: "center",
    zIndex: 1000,
    padding: 12,
  },
  modal: {
    width: "100%",
    maxWidth: 520,
    background: "#fff",
    borderRadius: 10,
    padding: 16,
    boxShadow: "0 10px 30px rgba(0,0,0,0.2)",
  },
  label: { display: "block", marginBottom: 6, fontWeight: 600 },
  input: {
    width: "100%",
    padding: "10px 12px",
    border: "1px solid #e5e7eb",
    borderRadius: 8,
    outline: "none",
  },
  primaryBtn: {
    background: "#0d6efd",
    color: "#fff",
    border: 0,
    padding: "10px 14px",
    borderRadius: 8,
    cursor: "pointer",
  },
  secondaryBtn: {
    background: "#f3f4f6",
    color: "#111827",
    border: 0,
    padding: "10px 14px",
    borderRadius: 8,
    cursor: "pointer",
  },
  error: { color: "#b91c1c", fontSize: 12, marginTop: 4 },
};
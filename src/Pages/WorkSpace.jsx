import React from "react";
import BookAppointment from "../components/BookAppointment";
import DoctorList from "../components/DoctorList";
import RegisterPatient from "../components/RegisterPatient";
import AppointmentList from "../components/AppointmentList";
import AddDoctor from "../components/AddDoctor";
import "../styles/workspace.css";

function getRole() {
  let role = localStorage.getItem("role") || "";
  return role.replace("ROLE_", "").toUpperCase();
}

export default function Workspace() {
  const role = getRole();

 if (role === "PATIENT") {
  return (
    <div className="workspace">

      <div className="top-grid">
        <Card title="Book Appointment">
          <BookAppointment />
        </Card>

        <Card title="Register Patient">
          <RegisterPatient />
        </Card>
      </div>

      <div className="bottom-scroll">
        <Card title="Doctor List">
          <DoctorList />
        </Card>
      </div>

    </div>
  );
}

  if (role === "DOCTOR") {
    return (
      <Card title="Patient Appointments">
        <AppointmentList />
      </Card>
    );
  }

  if (role === "ADMIN") {
    return (
      <div style={{ display: "grid", gap: 40 }}>
        <Card title="">
          <AddDoctor />
        </Card>

        <Card title="All Appointments">
          <AppointmentList />
        </Card>
      </div>
    );
  }
}

function Card({ title, children }) {
  return (
    <section className="card">
      <h3>{title}</h3>
      {children}
    </section>
  );
}

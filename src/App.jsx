import { BrowserRouter, Routes, Route } from "react-router-dom";
import Login from "./Pages/Login";
import Register from "./Pages/Regsiter";
import BookAppointment from "./components/BookAppointment";
import RegisterPatient from "./components/RegisterPatient";
import DoctorList from "./components/AddDoctor";
import AppointmentList from "./components/AppointmentList";
import Workspace from "./Pages/WorkSpace";
import ProtectedRoute from "./components/ProtectedRoute";
import AddDoctor from "./components/AddDoctor";
import Layout from "./components/Layout";
import "./style.css";

export default function App() {
  return (
     <div className="container">
      <h1> HEALTHCARE MANAGEMENT SYSTEM</h1>
    <div className="row">
    <BrowserRouter>
      <Routes>
        {/* Public */}
        <Route path="/" element={<Login />} />
        <Route path="/login" element={<Login />}/>
        <Route path="/register" element={<Register />}/>
        

        {/* Protected with layout */}
        <Route path="/" element={
          <ProtectedRoute>
            <Layout />
          </ProtectedRoute>
        }>
                   <Route path="workspace" element={<Workspace />} />

          <Route path="book-appointment" element={<BookAppointment />} />
          <Route path="book-patient" element={<RegisterPatient />} />
          <Route path="doctor-list" element={<DoctorList />} />
          <Route path="appointments" element={<AppointmentList />} />
          <Route path="add-doctor" element={<AddDoctor />} />

          
        </Route>

        
        

        {/* Fallback */}
        <Route path="*" element={<Login />} />
      </Routes>
    </BrowserRouter>
    </div></div>
  );
}
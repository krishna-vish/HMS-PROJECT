import React, { useEffect, useState } from "react";
import api from "../api/axiosconfig.jsx";

function DoctorList() {
  const [doctors, setDoctors] = useState([]);

  useEffect(() => {
    fetchDoctors();
  }, []);

  const fetchDoctors = async () => {
    const response = await api.get("/doctors");
    setDoctors(response.data);
  };

  return (
    <div className="card">
      <ul>
        {doctors.map((doctor) => (
          <li key={doctor.id}>
            {doctor.name} - {doctor.specialization} - ₹ {doctor.consultingFee}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default DoctorList;
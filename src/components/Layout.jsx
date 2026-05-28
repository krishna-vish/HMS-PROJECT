import { Link, Outlet, useNavigate } from "react-router-dom";
import { logout } from "../api/authService";

export default function Layout() {
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <div style={{display:"flow-root", gridTemplateColumns:"80px 1fr", minHeight:"100vh"}}>
      <aside style={{ padding:"16px"}}>
        
        <nav style={{display:"grid", gap:"8px"}}>
         
          <button style={{marginLeft: 500,backgroundColor:"white"}} onClick={handleLogout}>Logout</button>
        </nav>
      </aside>
      <main style={{padding:"0px"}}>
        <Outlet />
      </main>
    </div>
  );
}
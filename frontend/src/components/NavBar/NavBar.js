import React, { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";
import { Link, useNavigate } from "react-router-dom";
import "./NavBar.css"; // Import the CSS file

const Navbar = () => {
  const { auth, logout } = useContext(AuthContext);
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  const renderAdminLinks = () => (
    <>
      <Link to="/admin-dashboard">Dashboard</Link>
      <Link to="/add-movies">Add Movies</Link>
      <Link to="/add-theater-owner">Add Theater Owner</Link>
      <button onClick={handleLogout} className="logout-button">
        Logout
      </button>
    </>
  );

  const renderUserLinks = () => (
    <>
      <Link to="/user-dashboard">Dashboard</Link>
      <Link to="/profile">Profile</Link>
      <button onClick={handleLogout} className="logout-button">
        Logout
      </button>
    </>
  );

  const renderOwnerLinks = () => (
    <>
      <Link to="/owner-dashboard">Dashboard</Link>
      <Link to="/add-theater">Manage Theater</Link>
      <Link to="/add-show">Manage Show</Link>
      <button onClick={handleLogout} className="logout-button">
        Logout
      </button>
    </>
  );

  return (
    <nav className="navbar">
      <div className="logo-container">
        <img src="/Img/LOGO.jpeg" alt="PopcornPal Logo" className="navbar-logo" />
        <span className="app-name">PopcornPal</span>
      </div>
      <div className="nav-links">
        {auth.role === "ADMIN" && renderAdminLinks()}
        {auth.role === "USER" && renderUserLinks()}
        {auth.role === "OWNER" && renderOwnerLinks()}
      </div>
    </nav>
  );
};

export default Navbar;

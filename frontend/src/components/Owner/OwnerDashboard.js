import React, { useState, useEffect } from "react";
import api from "../../services/api";
import "./OwnerDashboard.css";
import { useNavigate } from "react-router-dom";

const OwnerDashboard = () => {
  const [theaterShowCount, setTheaterShowCount] = useState([]);
  const [theaters, setTheaters] = useState([]);
  const [theaterOccupancy, settheaterOccupancy] = useState([]);
  const [error, setError] = useState("");
  const navigate = useNavigate();

  // Fetch data on load
  const fetchData = async () => {
    try {
      const [theaterResponse, theaterOccupancyResponse, theatersResponse] = await Promise.all([
        api.get("/theaterOwner/theaterVsShowCount"), // Fetch registered theaters
        api.get("/theaterOwner/show-occupancy"), // Fetch show occupancy
        api.get("/theaterOwner/theaterList"), // Fetch shows
      ]);
      setTheaterShowCount(theaterResponse.data);
      setTheaters(theatersResponse.data);
      settheaterOccupancy(theaterOccupancyResponse.data);
      setError(""); // Clear previous errors
    } catch (err) {
      setError("Failed to fetch data. Please try again.");
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  const totalShowCount = theaterShowCount.reduce((sum, theater) => sum + (theater.showCount || 0), 0);

  // Add Theater
  const handleAddTheater = () => {
    // Navigate or open a modal for adding a theater
    navigate("/add-theater");
    console.log("Add Theater clicked");
  };

  // Add Show
  const handleAddShow = () => {
    // Navigate or open a modal for adding a show
    navigate("/add-show");
    console.log("Add Show clicked");
  };

  return (
    <div className="owner-dashboard">
      <h1 className="dashboard-title">Theater Owner Dashboard</h1>
      {error && <p className="error">{error}</p>}

      {/* Summary Section */}
      <div className="summary-cards">
        <div className="card">
          <h2>Total Theaters</h2>
          <p>{theaters.length}</p>
        </div>
        <div className="card">
          <h2>Total Shows</h2>
          <p>{totalShowCount}</p>
        </div>
      </div>

      {/* Create Actions */}
      <div className="actions">
        <button className="add-button" onClick={handleAddTheater}>
          Add Theater
        </button>
        <button className="add-button" onClick={handleAddShow}>
          Add Show
        </button>
      </div>

      {/* Theaters and Show Occupancy Tables */}
      <div className="horizontal-tables">
        {/* Theaters Table */}
        <div className="table-wrapper">
          <h2>Theaters and Shows</h2>
          <table>
            <thead>
              <tr>
                <th>Theater Name</th>
                <th>Show Count</th>
              </tr>
            </thead>
            <tbody>
              {theaterShowCount.length ? (
                theaterShowCount.map((theater) => (
                  <tr key={theater.name}>
                    <td>{theater.name}</td>
                    <td>{theater.showCount}</td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="2">No theaters or shows found.</td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
        <div className="table-wrapper">
          <h2>Show Occupancy</h2>
          <table>
            <thead>
              <tr>
                <th>Theater Name</th>
                <th>Occupancy (%)</th>
              </tr>
            </thead>
            <tbody>
              {theaterOccupancy.length ? (
                theaterOccupancy.map((show) => (
                  <tr key={show.name}>
                    <td>{show.name}</td>
                    <td>{show.occupancy}</td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="2">No occupancy data found.</td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>

      {/* All Theaters */}
      <div className="table-wrapper">
        <h2>All Theaters</h2>
        <table>
          <thead>
            <tr>
              <th>Theater Name</th>
              <th>Location</th>
            </tr>
          </thead>
          <tbody>
            {theaters.length ? (
              theaters.map((theater) => (
                <tr key={theater.name}>
                  <td>{theater.name}</td>
                  <td>{theater.address}</td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="2">No theaters found.</td>
              </tr>
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default OwnerDashboard;

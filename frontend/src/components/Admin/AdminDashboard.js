import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import api from "../../services/api";
import "./AdminDashboard.css";

const AdminDashboard = () => {
  const navigate = useNavigate();
  const [theaterOwners, setTheaterOwners] = useState([]);
  const [users, setUsers] = useState([]);
  const [movies, setMovies] = useState([]);
  const [error, setError] = useState("");
  const [syncMessage, setSyncMessage] = useState("");

  // Fetch data on load
  const fetchData = async () => {
    try {
      const [ownerResponse, userResponse, movieResponse] = await Promise.all([
        api.get("/admin/theater-owners"), // Endpoint for theater owners
        api.get("/admin/users"), // Endpoint for users
        api.get("/movies"), // Fetch all movies
      ]);
      setTheaterOwners(ownerResponse.data);
      setUsers(userResponse.data);
      setMovies(movieResponse.data);
      setError(""); // Clear any previous errors
    } catch (err) {
      setError("Failed to fetch data. Please try again.");
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  // Navigate to add forms
  const handleCreateTheaterOwner = () => navigate("/add-theater-owner");
  const handleAddMovies = () => navigate("/add-movies");

  // Delete a movie
  const handleDeleteMovie = async (id) => {
    try {
      await api.delete(`/movies/${id}`);
      setMovies((prev) => prev.filter((movie) => movie.id !== id));
    } catch (err) {
      setError("Failed to delete movie.");
    }
  };

  // Sync movies
  const handleSyncMovies = async () => {
    try {
      const response = await api.get("/admin/syncMovies"); // Trigger sync endpoint
      setSyncMessage(response.data.message || "Movies synchronized successfully!");
      alert("Movies synchronized successfully!");
      await fetchData(); // Refetch all data after successful sync
    
    } catch (err) {
      setSyncMessage("Failed to sync movies. Please try again.");
    }
  };

  return (
    <div className="admin-dashboard">
      <h1 className="dashboard-title">Admin Dashboard</h1>
      {error && <p className="error">{error}</p>}
      {syncMessage && <p className="sync-message">{syncMessage}</p>}

      {/* Summary Section */}
      <div className="summary-cards">
        <div className="card">
          <h2>Total Users</h2>
          <p>{users.length}</p>
        </div>
        <div className="card">
          <h2>Total Theater Owners</h2>
          <p>{theaterOwners.length}</p>
        </div>
        <div className="card">
          <h2>Total Movies</h2>
          <p>{movies.length}</p>
        </div>
      </div>

      {/* Create Actions */}
      <div className="actions">
        <button onClick={handleCreateTheaterOwner}>Create Theater Owner</button>
        <button onClick={handleAddMovies}>Add Movies</button>
        <button className="sync-button" onClick={handleSyncMovies}>
          Sync Movies
        </button>
      </div>

      {/* Horizontal Tables for Theater Owners and Users */}
      <div className="horizontal-tables">
        {/* Users Table */}
        <div className="table-wrapper">
          <h2>Users</h2>
          <table>
            <thead>
              <tr>
                <th>User Name</th>
                <th>Booking Count</th>
              </tr>
            </thead>
            <tbody>
              {users.length ? (
                users.map((user) => (
                  <tr key={user.userName}>
                    <td>{user.userName}</td>
                    <td>{user.bookingCount}</td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="2">No users found.</td>
                </tr>
              )}
            </tbody>
          </table>
        </div>

        {/* Theater Owners Table */}
        <div className="table-wrapper">
          <h2>Theater Owners</h2>
          <table>
            <thead>
              <tr>
                <th>Theater Owner Name</th>
                <th>Theater Count</th>
              </tr>
            </thead>
            <tbody>
              {theaterOwners.length ? (
                theaterOwners.map((owner) => (
                  <tr key={owner.userName}>
                    <td>{owner.userName}</td>
                    <td>{owner.theaterCount}</td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="2">No theater owners found.</td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>

      {/* Movies Table */}
      <div className="table-wrapper">
        <h2>Movies</h2>
        <table>
          <thead>
            <tr>
              <th>Movie Title</th>
              <th>Action</th>
            </tr>
          </thead>
            <tbody>
              {movies.length ? (
                movies.map((movie) => (
                  <tr key={movie.id}>
                    <td>{movie.movieName}</td>
                    <td>
                      <button
                        className="delete-button"
                        onClick={() => handleDeleteMovie(movie.id)}
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="2">No movies found.</td>
                </tr>
              )}
            </tbody>
        </table>
      </div>
    </div>
  );
};

export default AdminDashboard;

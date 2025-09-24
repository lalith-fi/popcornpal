import React, { useState, useEffect } from "react";
import api from "../../services/api";
import "./AddShow.css";

const AddShow = () => {
  const [theaters, setTheaters] = useState([]);
  const [movies, setMovies] = useState([]);
  const [formValues, setFormValues] = useState({
    theaterId: "",
    movieId: "",
    date: "",
    time: "",
  });
  const [errors, setErrors] = useState({});
  const [message, setMessage] = useState("");

  const timeSlotsMap = {
    "09:00 AM":"09:00:00",
    "12:00 PM":"12:00:00", 
    "03:00 PM":"15:00:00",
    "06:00 PM":"18:00:00",
    "09:00 PM":"21:00:00"
  };

  useEffect(() => {
    const fetchTheatersAndMovies = async () => {
      try {
        const [theaterResponse, movieResponse] = await Promise.all([
          api.get("/theater/getMyTheaters"),
          api.get("/movies/getAllMovies"),
        ]);

        setTheaters(theaterResponse.data);
        setMovies(movieResponse.data);
      } catch (error) {
        if (error.response?.status === 404) {
          setMessage("No theaters or movies found. Please add them first.");
        } else if (error.response?.status === 401) {
          setMessage("Unauthorized access. Please log in.");
        } else {
          setMessage("An unexpected error occurred.");
        }
      }
    };

    fetchTheatersAndMovies();
  }, []);

  const validateForm = () => {
    const newErrors = {};
    const today = new Date();
    const selectedDate = new Date(formValues.date);

    if (!formValues.theaterId) newErrors.theaterId = "Theater is required.";
    if (!formValues.movieId) newErrors.movieId = "Movie is required.";
    if (!formValues.date) {
      newErrors.date = "Date is required.";
    } else if (selectedDate <= today) {
      newErrors.date = "Date must be greater than today.";
    }
    if (!formValues.time) newErrors.time = "Time slot is required.";
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormValues((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validateForm()) return;

    try {
      const response = await api.post("/show/addNew", formValues);
      setMessage(response.data);
      setFormValues({
        theaterId: "",
        movieId: "",
        date: "",
        time: "",
      });
    } catch (error) {
      if (error.response?.status === 400) {
        setMessage("Invalid data. Please check your inputs.");
      } else {
        setMessage("An unexpected error occurred.");
      }
    }
  };

  return (
    <div className="add-show-container">
      <h2>Add New Show</h2>
      {message && <p className="message">{message}</p>}
      <form className="add-show-form" onSubmit={handleSubmit}>
        <div className="form-group">
          <label>Theater</label>
          <select
            name="theaterId"
            value={formValues.theaterId}
            onChange={handleInputChange}
            className={`form-control ${errors.theaterId ? "error-border" : ""}`}
          >
            <option value="">Select a theater</option>
            {theaters.map((theater) => (
              <option key={theater.id} value={theater.id}>
                {theater.name}
              </option>
            ))}
          </select>
          {errors.theaterId && <p className="error">{errors.theaterId}</p>}
        </div>

        <div className="form-group">
          <label>Movie</label>
          <select
            name="movieId"
            value={formValues.movieId}
            onChange={handleInputChange}
            className={`form-control ${errors.movieId ? "error-border" : ""}`}
          >
            <option value="">Select a movie</option>
            {movies.map((movie) => (
              <option key={movie.id} value={movie.id}>
                {movie.movieName}
              </option>
            ))}
          </select>
          {errors.movieId && <p className="error">{errors.movieId}</p>}
        </div>

        <div className="form-group">
          <label>Date</label>
          <input
            type="date"
            name="date"
            value={formValues.date}
            onChange={handleInputChange}
            className={`form-control ${errors.date ? "error-border" : ""}`}
          />
          {errors.date && <p className="error">{errors.date}</p>}
        </div>

        <div className="form-group">
          <label>Time Slot</label>
          <select
            name="time"
            value={formValues.time}
            onChange={handleInputChange}
            className={`form-control ${errors.time ? "error-border" : ""}`}
          >
            <option value="">Select a time slot</option>
            {
              Object.keys(timeSlotsMap).map((slot, index) => (
                <option key={index} value={timeSlotsMap[slot]}>
                  {slot}
                </option>
              ))
            }
          </select>
          {errors.time && <p className="error">{errors.time}</p>}
        </div>

        <button type="submit" className="submit-button">
          Add Show
        </button>
      </form>
    </div>
  );
};

export default AddShow;

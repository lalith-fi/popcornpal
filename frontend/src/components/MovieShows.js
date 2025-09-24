import React, { useEffect, useState } from "react";
import { useParams, useLocation, useNavigate } from "react-router-dom";
import axios from "axios";
import "../styles/MovieShows.css";

const MovieShows = () => {
  const { movieId } = useParams();
  const location = useLocation();
  const navigate = useNavigate();
  const movieName = location.state?.movieName || "Movie"; // Fallback if movieName is not passed
  const [theaters, setTheaters] = useState([]);
  const [error, setError] = useState("");
  const [isLoading, setIsLoading] = useState(true); // Track loading state

  useEffect(() => {
    // Fetch theaters and shows for the movie
    axios
      .get(`http://localhost:8080/theater/shows/${movieId}`)
      .then((response) => {
        const theaterData = response.data;
        if (theaterData.length === 0) {
          setError("No shows available for this movie.");
        } else {
          setTheaters(theaterData);
          setError(""); // Clear any previous error
        }
      })
      .catch(() => {
        setError("No shows available for this movie");
      })
      .finally(() => {
        setIsLoading(false); // Mark loading as complete
      });
  }, [movieId]);

  const handleBack = () => {
    navigate(-1); // Navigate to the previous page
  };

  return (
    <div className="movie-shows-container">
      <div className="header">
        <h1>Shows for {movieName}</h1>
        <button className="back-button" onClick={handleBack}>
          Back
        </button>
      </div>
      {isLoading ? (
        <p className="loading">Loading shows...</p>
      ) : error ? (
        <p className="error">{error}</p>
      ) : (
        theaters.map((theater) => (
          <div key={theater.theaterId} className="theater-card">
            <h2>{theater.name}</h2>
            <p>{theater.address}</p>
            <div className="shows-container">
              {theater.shows.map((show) => (
                <div key={show.showId} className="show-card">
                  <p>Date: {new Date(show.date).toLocaleDateString()}</p>
                  <p>Time: {show.time}</p>
                  <a
                    href={`/movies/show/${show.showId}`}
                    className="show-button"
                    role="button"
                  >
                    Book Now
                  </a>
                </div>
              ))}
            </div>
          </div>
        ))
      )}
    </div>
  );
};

export default MovieShows;

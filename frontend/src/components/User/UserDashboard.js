import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import "../../styles/UserDashboard.css";
import Filters from "../Filters";

const UserDashboard = () => {
  const [allMovies, setAllMovies] = useState([]);
  const [displayedMovies, setDisplayedMovies] = useState([]);
  const [searchQuery, setSearchQuery] = useState("");
  const [selectedGenre, setSelectedGenre] = useState("");
  const [selectedLanguage, setSelectedLanguage] = useState("");
  const [error, setError] = useState("");
  const [activeTab, setActiveTab] = useState("Now Showing"); // Default: "Now Showing"
  const navigate = useNavigate();

  const genres = ["SCI_FI", "DRAMA", "ANIMATION", "THRILLER", "ACTION", "ROMANCE", "COMEDY", "HISTORICAL", "SPORTS", "SOCIAL", "WAR"];
  const languages = ["HINDI", "ENGLISH", "TELUGU", "TAMIL", "MARATHI", "PUNJAB", "KANNADA", "KOREAN", "SPANISH", "JAPANESE"];

  useEffect(() => {
    fetchAllMovies();
  }, []);

  const fetchAllMovies = () => {
    axios
      .get("http://localhost:8080/movies")
      .then((response) => {
        const movies = response.data;
        setAllMovies(movies);
        filterMoviesByTab("Now Showing", movies); // Default to "Now Showing"
        setError("");
      })
      .catch(() => {
        setError("Failed to load movies. Please try again later.");
      });
  };

  const filterMoviesByTab = (
    tab,
    movies = allMovies,
    genre = selectedGenre,
    language = selectedLanguage
  ) => {
    const today = new Date();
    today.setHours(0, 0, 0, 0); // Normalize to midnight for comparison

    let filteredMovies = [];
    if (tab === "Now Showing") {
      filteredMovies = movies.filter(
        (movie) => new Date(movie.releaseDate) <= today
      );
    } else if (tab === "Coming Soon") {
      filteredMovies = movies.filter(
        (movie) => new Date(movie.releaseDate) > today
      );
    }

    // Apply genre and language filters if provided
    if (genre) {
      filteredMovies = filteredMovies.filter((movie) => movie.genre === genre);
    }
    if (language) {
      filteredMovies = filteredMovies.filter((movie) => movie.language === language);
    }

    // Sort movies alphabetically by name
    filteredMovies.sort((a, b) => a.movieName.localeCompare(b.movieName));

    setDisplayedMovies(filteredMovies);
    setError(
      filteredMovies.length === 0
        ? `No movies available for the applied filters`
        : ""
    );
  };

  const handleTabClick = (tab) => {
    setActiveTab(tab);
    setSelectedGenre(""); // Reset filters when switching tabs
    setSelectedLanguage("");
    setSearchQuery(""); // Clear search query when switching tabs
    filterMoviesByTab(tab); // Reapply the active tab filtering logic
  };

  const handleSearch = (e) => {
    e.preventDefault();
    const query = searchQuery.trim().toLowerCase();
    if (!query) {
      filterMoviesByTab(activeTab); // Reset movies to match active tab
      return;
    }

    const filtered = allMovies
      .filter((movie) =>
        activeTab === "Now Showing"
          ? new Date(movie.releaseDate) <= new Date()
          : new Date(movie.releaseDate) > new Date()
      )
      .filter((movie) =>
        movie.movieName.toLowerCase().includes(query)
      );

    if (filtered.length === 0) {
      setError("No matching movies found for the search");
    } else {
      setError(""); // Clear any previous errors
    }

    setDisplayedMovies(filtered);
  };

  const handleFilterSubmit = (e) => {
    e.preventDefault();
    filterMoviesByTab(activeTab); // Apply filters based on the active tab
    setSearchQuery(""); // Clear search query when filters are applied
  };

  const handleClearFilters = () => {
    setSelectedGenre(""); // Clear genre
    setSelectedLanguage(""); // Clear language

    // Ensure the movies are reset for the active tab immediately
    filterMoviesByTab(activeTab, allMovies, "", "");
    setSearchQuery(""); // Clear the search input
  };

  const handleViewDetails = (movieId, movieName) => {
    if (!movieId) {
      console.error("Movie ID is null or undefined:", movieId);
      return;
    }
    setSearchQuery("");
    navigate(`/movies/shows/${movieId}`, { state: { movieName } });
  }

  return (
    <div className="dashboard-container">
      {/* Search Bar at the top */}
      <div className="search-bar">
        <form onSubmit={handleSearch}>
          <input
            type="text"
            placeholder="Search for a movie..."
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
          />
          <button type="submit">Search</button>
        </form>
      </div>

      <div className="dashboard-content">
        {/* Sidebar for filters */}
        <div className="sidebar">
          <Filters
            genres={genres}
            languages={languages}
            selectedGenre={selectedGenre}
            setSelectedGenre={setSelectedGenre}
            selectedLanguage={selectedLanguage}
            setSelectedLanguage={setSelectedLanguage}
            handleFilterSubmit={handleFilterSubmit}
            handleClearFilters={handleClearFilters}
          />
        </div>

        {/* Main content */}
        <div className="content">
          {/* "Now Showing" and "Explore Upcoming Movies" Section */}
          <div className="movie-category-section">
            <span
              className={`category-heading ${
                activeTab === "Now Showing" ? "active-category" : ""
              }`}
              onClick={() => handleTabClick("Now Showing")}
            >
              Now Showing
            </span>
            <span
              className={`category-heading ${
                activeTab === "Coming Soon" ? "active-category" : ""
              }`}
              onClick={() => handleTabClick("Coming Soon")}
            >
              Explore Upcoming Movies →
            </span>
          </div>

          {/* Movie grid */}
          {error && <p className="error">{error}</p>}
          <div className="movie-grid">
            {displayedMovies.map((movie) => (
              <div key={movie.id} className="movie-card">
                <h2>{movie.movieName}</h2>
                <p>Genre: {movie.genre}</p>
                <p>Language: {movie.language}</p>
                <p>Duration: {movie.duration} mins</p>
                <p>
                  Release Date: {new Date(movie.releaseDate).toLocaleDateString()}
                </p>
                <button onClick={() => handleViewDetails(movie.id, movie.movieName)}>
  View Details
</button>

              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

export default UserDashboard;

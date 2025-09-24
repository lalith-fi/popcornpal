import React from "react";
import "../styles/Filters.css"
const Filters = ({
  genres,
  languages,
  selectedGenre,
  setSelectedGenre,
  selectedLanguage,
  setSelectedLanguage,
  handleFilterSubmit,
  handleClearFilters,
}) => {
  return (
    <div className="filters-section">
      <h3>Filters</h3>
      <form onSubmit={handleFilterSubmit}>
        <div className="filter-group">
          <h4>Languages</h4>
          <div className="filter-options">
            {languages.map((language) => (
              <button
                key={language}
                type="button"
                className={`filter-button ${
                  selectedLanguage === language ? "active" : ""
                }`}
                onClick={() =>
                  setSelectedLanguage(
                    selectedLanguage === language ? "" : language
                  )
                }
              >
                {language}
              </button>
            ))}
          </div>
        </div>

        <div className="filter-group">
          <h4>Genres</h4>
          <div className="filter-options">
            {genres.map((genre) => (
              <button
                key={genre}
                type="button"
                className={`filter-button ${
                  selectedGenre === genre ? "active" : ""
                }`}
                onClick={() =>
                  setSelectedGenre(selectedGenre === genre ? "" : genre)
                }
              >
                {genre}
              </button>
            ))}
          </div>
        </div>

        <div className="filter-buttons">
          <button type="submit" className="submit-filters">
            Apply Filters
          </button>
          <button
            type="button"
            onClick={handleClearFilters}
            className="clear-filters"
          >
            Clear Filters
          </button>
        </div>
      </form>
    </div>
  );
};

export default Filters;

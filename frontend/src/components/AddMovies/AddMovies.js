import React, { useState } from "react";
import { Genre, Language } from "../../Enum"; // Assuming these enums are available
import api from "../../services/api";
const AddMovie = () => {
    const [formData, setFormData] = useState({
        movieName: "",
        genre: "",
        language: "",
        duration: "",
        releaseDate: "",
        rating: "0",
    });

    const [errors, setErrors] = useState({
        movieName: "",
        genre: "",
        language: "",
        duration: "",
        releaseDate: "",
        rating: "",
    });

    const [successMessage, setSuccessMessage] = useState("");
    const [error, setError] = useState("");
  

    const handleInputChange = (e) => {
        const { name, value } = e.target;
        setFormData({
            ...formData,
            [name]: value,
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        let formIsValid = true;
        let newErrors = { ...errors };

        // Validate movie name
        if (!formData.movieName) {
            newErrors.movieName = "Movie name is required.";
            formIsValid = false;
        } else {
            newErrors.movieName = "";
        }

        // Validate genre
        if (!formData.genre) {
            newErrors.genre = "Genre is required.";
            formIsValid = false;
        } else {
            newErrors.genre = "";
        }

        // Validate language
        if (!formData.language) {
            newErrors.language = "Language is required.";
            formIsValid = false;
        } else {
            newErrors.language = "";
        }

        // Validate duration
        if (!formData.duration || formData.duration <= 0) {
            newErrors.duration = "Duration must be a positive number.";
            formIsValid = false;
        } else {
            newErrors.duration = "";
        }

        // Validate release date
        if (!formData.releaseDate) {
            newErrors.releaseDate = "Release date is required.";
            formIsValid = false;
        } else {
            newErrors.releaseDate = "";
        }

        // Validate rating
        if (!formData.rating || formData.rating < 0 || formData.rating > 10) {
            newErrors.rating = "Rating must be between 0 and 10.";
            formIsValid = false;
        } else {
            newErrors.rating = "";
        }

        setErrors(newErrors);

        if (formIsValid) {
            console.log("Movie Data:", formData);
            try {
                // Send POST request with the form data
                const response = await api.post("/movies", formData);

                if (response.status === 201) {
                    setSuccessMessage("Movie added successfully!");
                    // Reset form data after successful submission
                    setFormData({
                        movieName: "",
                        genre: "",
                        language: "",
                        duration: "",
                        releaseDate: "",
                        rating: "0",
                    });
                }
            } catch (error) {
                if (error.response) {
                    // Handle error responses
                    if (error.response.status === 403) {
                        setError("You are not authorized to add a movie.");
                    } else if (error.response.status === 500) {
                        setError("Internal server error. Please try again later.");
                    } else {
                        setError("An unexpected error occurred.");
                    }
                } else {
                    setError("Network error. Please check your connection.");
                }
            }
        }
    };

    return (
        <div style={styles.container}>
            <h2 style={styles.header}>Add Movie</h2>
            <form onSubmit={handleSubmit} style={styles.form}>
                <div style={styles.formGroup}>
                    <label style={styles.label}>Movie Name:</label>
                    <input
                        type="text"
                        name="movieName"
                        value={formData.movieName}
                        onChange={handleInputChange}
                        style={styles.input}
                    />
                    {errors.movieName && (
                        <span style={styles.error}>{errors.movieName}</span>
                    )}
                </div>

                <div style={styles.formGroup}>
                    <label style={styles.label}>Genre:</label>
                    <select
                        name="genre"
                        value={formData.genre}
                        onChange={handleInputChange}
                        style={styles.input}
                    >
                        <option value="">Select Genre</option>
                        {Object.keys(Genre).map((key) => (
                            <option key={key} value={key}>
                                {Genre[key]}
                            </option>
                        ))}
                    </select>
                    {errors.genre && <span style={styles.error}>{errors.genre}</span>}
                </div>

                <div style={styles.formGroup}>
                    <label style={styles.label}>Language:</label>
                    <select
                        name="language"
                        value={formData.language}
                        onChange={handleInputChange}
                        style={styles.input}
                    >
                        <option value="">Select Language</option>
                        {Object.keys(Language).map((key) => (
                            <option key={key} value={key}>
                                {Language[key]}
                            </option>
                        ))}
                    </select>
                    {errors.language && (
                        <span style={styles.error}>{errors.language}</span>
                    )}
                </div>

                <div style={styles.formGroup}>
                    <label style={styles.label}>Duration (minutes):</label>
                    <input
                        type="number"
                        name="duration"
                        value={formData.duration}
                        min={120}
                        max={210}
                        onChange={handleInputChange}
                        style={styles.input}
                    />
                    {errors.duration && (
                        <span style={styles.error}>{errors.duration}</span>
                    )}
                </div>

                <div style={styles.formGroup}>
                    <label style={styles.label}>Release Date:</label>
                    <input
                        type="date"
                        name="releaseDate"
                        value={formData.releaseDate}
                        onChange={handleInputChange}
                        style={styles.input}
                    />
                    {errors.releaseDate && (
                        <span style={styles.error}>{errors.releaseDate}</span>
                    )}
                </div>

                {/* <div style={styles.formGroup}>
          <label style={styles.label}>Rating:</label>
          <input
            type="number"
            name="rating"
            value={formData.rating}
            onChange={handleInputChange}
            style={styles.input}
            min="0"
            max="10"
            step="0.1"
          />
          {errors.rating && <span style={styles.error}>{errors.rating}</span>}
        </div> */}

                <button type="submit" style={styles.submitButton}>
                    Add Movie
                </button>
            </form>

            {successMessage && <p style={{ color: "green" }}>{successMessage}</p>}
            {error && <p style={{ color: "red" }}>{error}</p>}
        </div>
    );
};

// Inline styling
const styles = {
    container: {
        width: "100%",
        maxWidth: "600px",
        margin: "0 auto",
        padding: "20px",
        backgroundColor: "#f9f9f9",
        borderRadius: "8px",
        boxShadow: "0 4px 8px rgba(0, 0, 0, 0.1)",
    },
    header: {
        textAlign: "center",
        fontSize: "24px",
        marginBottom: "20px",
    },
    form: {
        display: "flex",
        flexDirection: "column",
    },
    formGroup: {
        marginBottom: "15px",
    },
    label: {
        fontSize: "14px",
        marginBottom: "5px",
        fontWeight: "bold",
    },
    input: {
        padding: "10px",
        fontSize: "14px",
        border: "1px solid #ccc",
        borderRadius: "4px",
    },
    submitButton: {
        padding: "10px 15px",
        fontSize: "16px",
        backgroundColor: "#4CAF50",
        color: "white",
        border: "none",
        borderRadius: "4px",
        cursor: "pointer",
        transition: "background-color 0.3s ease",
    },
    submitButtonHover: {
        backgroundColor: "#45a049",
    },
    error: {
        color: "red",
        fontSize: "12px",
    },
};

export default AddMovie;

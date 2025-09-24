import React, { useState, useEffect } from "react";
import { useNavigate, useLocation } from "react-router-dom";
import api from "../../services/api"; 

const AddTheaterSeat = () => {
  const navigate = useNavigate();
  const location = useLocation();
  const theater = location.state?.theater; 

  // State for the form fields
  const [seatDetails, setSeatDetails] = useState({
    address: theater?.address || "",
    noOfSeatInRow: "",
    noOfPremiumSeat: "",
    noOfClassicSeat: "",
  });

  // Error messages and form validation
  const [error, setError] = useState("");
  const [successMessage, setSuccessMessage] = useState("");

  // Handle form field changes
  const handleChange = (e) => {
    const { name, value } = e.target;
    setSeatDetails({ ...seatDetails, [name]: value });
  };

  // Basic form validation
  const validateForm = () => {
    if (!seatDetails.noOfSeatInRow || !seatDetails.noOfPremiumSeat || !seatDetails.noOfClassicSeat) {
      setError("All fields except Address are required.");
      return false;
    }

    if (seatDetails.noOfSeatInRow <= 0 || seatDetails.noOfPremiumSeat < 0 || seatDetails.noOfClassicSeat < 0) {
      setError("Invalid input for seats. Please enter valid positive numbers.");
      return false;
    }

    setError(""); // Clear any previous error
    return true;
  };

  // Reset form after submission
  const resetForm = () => {
    setSeatDetails({
      noOfSeatInRow: "",
      noOfPremiumSeat: "",
      noOfClassicSeat: "",
    });
    setSuccessMessage("");
    setError("");
  };

  // Handle form submission
  const handleSubmit = async (e) => {
    e.preventDefault();
    setSuccessMessage("");
    setError("");

    if (!validateForm()) return;

    try {
      const response = await api.post("/theater/addTheaterSeat", seatDetails, {
        headers: {
          "Authorization": `Bearer ${localStorage.getItem("token")}`,
        },
      });

      if (response.status === 201) {
        setSuccessMessage("Theater seats added successfully!");
        resetForm();
        navigate("/owner-dashboard"); // Redirect to a list of theaters or other relevant page
      } else if (response.status === 400) {
        setError("Bad Request: Please check the data you provided.");
      } else if (response.status === 401) {
        setError("Unauthorized: Please log in again.");
      } else {
        setError("An unexpected error occurred.");
      }
    } catch (err) {
      if (!err.response) {
        setError("Network error: Please check your internet connection.");
      } else {
        setError(`Error: ${err.response.data || err.message}`);
      }
    }
  };

  // Effect hook to handle any side-effects like checking if theater is valid
  useEffect(() => {
    if (!theater) {
      navigate("/add-theater"); // If no theater data passed, navigate back to create theater
    }
  }, [theater, navigate]);

  return (
    <div style={styles.container}>
      <h2 style={styles.title}>Add Theater Seats for {theater?.name}</h2>

      {successMessage && <p style={styles.successMessage}>{successMessage}</p>}
      {error && <p style={styles.errorMessage}>{error}</p>}

      <form onSubmit={handleSubmit} style={styles.form}>
      <div style={styles.formGroup}>
        <label style={styles.label}>Theater Address</label>
        <input
            type="text"
            name="address"
            value={seatDetails.address}
            readOnly
            style={{
            ...styles.input,
            backgroundColor: "#f8f9fa", // Light background for readonly
            cursor: "not-allowed", // Indicates non-editable
            borderColor: "#ddd", // Muted border color
            }}
        />
        </div>

        <div style={styles.formGroup}>
          <label style={styles.label}>Number of Seats in Row</label>
          <input
            type="number"
            name="noOfSeatInRow"
            value={seatDetails.noOfSeatInRow}
            onChange={handleChange}
            required
            style={styles.input}
          />
        </div>

        <div style={styles.formGroup}>
          <label style={styles.label}>Number of Premium Seats</label>
          <input
            type="number"
            name="noOfPremiumSeat"
            value={seatDetails.noOfPremiumSeat}
            onChange={handleChange}
            required
            style={styles.input}
          />
        </div>

        <div style={styles.formGroup}>
          <label style={styles.label}>Number of Classic Seats</label>
          <input
            type="number"
            name="noOfClassicSeat"
            value={seatDetails.noOfClassicSeat}
            onChange={handleChange}
            required
            style={styles.input}
          />
        </div>

        <button type="submit" style={styles.submitButton}>
          Add Seats
        </button>
      </form>
    </div>
  );
};

const styles = {
  container: {
    padding: "20px",
    maxWidth: "500px",
    margin: "0 auto",
    backgroundColor: "#f4f4f9",
    borderRadius: "8px",
    boxShadow: "0 4px 8px rgba(0, 0, 0, 0.1)",
  },
  title: {
    textAlign: "center",
    fontSize: "24px",
    marginBottom: "20px",
    color: "#333",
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
    marginBottom: "8px",
    color: "#555",
  },
  input: {
    width: "100%",
    padding: "10px",
    border: "1px solid #ddd",
    borderRadius: "4px",
    fontSize: "14px",
    outline: "none",
    transition: "border-color 0.3s",
  },
  submitButton: {
    padding: "12px 20px",
    background: "#007BFF",
    color: "#FFF",
    border: "none",
    borderRadius: "4px",
    cursor: "pointer",
    fontSize: "16px",
    transition: "background-color 0.3s",
  },
  successMessage: {
    color: "green",
    fontSize: "16px",
    marginBottom: "10px",
    textAlign: "center",
  },
  errorMessage: {
    color: "red",
    fontSize: "16px",
    marginBottom: "10px",
    textAlign: "center",
  },
};

export default AddTheaterSeat;

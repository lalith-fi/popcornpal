import React, { useState } from "react";
import api from "../../services/api"; 
import { useNavigate } from "react-router-dom";

const AddTheater = () => {
  const [theater, setTheater] = useState({
    name: "",
    address: "",
  });
  const [prevTheater, setPrevTheater] = useState(null);
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handleChange = (e) => {
    const { name, value } = e.target;
    setTheater({ ...theater, [name]: value });
  };

  const validateForm = () => {
    if (!theater.name || !theater.address) {
      setError("Both name and address are required.");
      return false;
    }
    return true;
  };

  const resetForm = () => {
    setTheater({ name: "", address: "" });
    // setMessage("");
    // setError("");
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setMessage("");
    setError("");

    if (!validateForm()) return;

    try {
      const response = await api.post("/theater/addNew", theater);

      if (response.status === 201) {
        setMessage("Theater created successfully!");
        setPrevTheater(theater);
        // navigate("/add-theater-seat", { state: { theater: theater } });
      } else {
        setError(`Error: ${response.data}`);
      }

      resetForm();
    } catch (err) {
      if (!err.response) {
        setError("Network error: Please check your internet connection.");
      } else {
        // Handle specific status codes
        if (err.response.status === 409) {
          setError("Theater already exists. Please try with a different name.");
        } else if (err.response.status === 400) {
          setError("Bad request: Invalid input.");
        } else if (err.response.status === 401) {
          setError("Unauthorized: Please log in to add a theater.");
        } else if (err.response.status === 404) {
          setError("Resource not found.");
        } else {
          setError(`Error: ${err.response.data || err.message}`);
        }
      }
      resetForm();
    }
  };

  return (
    <div style={styles.container}>
      <h2 style={styles.title}>Create New Theater</h2>
      {message && <p style={styles.successMessage}>{message}</p>}
      {error && <p style={styles.errorMessage}>{error}</p>}
      <form onSubmit={handleSubmit} style={styles.form}>
        <div style={styles.formGroup}>
          <label style={styles.label}>Theater Name</label>
          <input
            type="text"
            name="name"
            value={theater.name}
            onChange={handleChange}
            required
            style={styles.input}
          />
        </div>
        <div style={styles.formGroup}>
          <label style={styles.label}>Theater Address</label>
          <input
            type="text"
            name="address"
            value={theater.address}
            onChange={handleChange}
            required
            style={styles.input}
          />
        </div>
        <button type="submit" style={styles.submitButton}>
          Create Theater
        </button>
      </form>
        <br />
      {message && (
        <button
          onClick={() =>
            navigate("/add-theater-seat", { state: { theater: prevTheater } })
          }
          style={styles.submitButton}
        >
          Go to Add Theater Seat
        </button>
      )}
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

export default AddTheater;

import React, { useState } from "react";
import api from "../../services/api";

const CreateTheaterOwner = () => {
  const [theaterOwner, setTheaterOwner] = useState({
    username: "",
    password: "",
    age: "",
    gender: "",
    email: "",
    role: "OWNER",
  });
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");

  const handleChange = (e) => {
    const { name, value } = e.target;
    setTheaterOwner({ ...theaterOwner, [name]: value });
  };

  const handleConfirmPasswordChange = (e) => {
    setConfirmPassword(e.target.value);
  };

  const resetForm = () => {
    setTheaterOwner({
      username: "",
      password: "",
      age: "",
      gender: "",
      email: "",
    });
    // setMessage("");
    // setError("");
    setConfirmPassword("");
  };

  const validateForm = () => {
    if (theaterOwner.password !== confirmPassword) {
      setError("Passwords do not match.");
      return false;
    }
    if(theaterOwner.password.length<6){
        setError("Password must be at least 6 characters long.");
      return false;
    }
    if (theaterOwner.age < 18 || theaterOwner.age > 100) {
      setError("Age must be between 18 and 100.");
      return false;
    }
    if (!theaterOwner.username || !theaterOwner.password || !theaterOwner.email || !theaterOwner.gender || !theaterOwner.age) {
      setError("All fields are required.");
      return false;
    }
    // Email format validation
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(theaterOwner.email)) {
      setError("Please enter a valid email address.");
      return false;
    }
    // Username format validation
    if (!/^[a-zA-Z0-9_]{3,50}$/.test(theaterOwner.username)) {
      setError("Username must be between 3 and 50 characters and contain only alphanumeric characters and underscores.");
      return false;
    }
    return true;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setMessage("");
    setError("");

    // Validate form before sending the request
    if (!validateForm()) return;

    try {
      const response = await api.post("/admin/addTheaterOwner", theaterOwner);

      switch (response.status) {
        case 200:
          setMessage("Theater owner "+ response.data.username +" created successfully!");
          break;
        case 201:
          setMessage("Theater owner has been created.");
          break;
        case 400:
          setError("Bad Request: Please check the data entered.");
          break;
        case 401:
          setError("Unauthorized: Session expired or invalid token.");
          break;
        case 404:
          setError("Not Found: The resource could not be found.");
          break;
        case 409:
            setError("Conflict: Username or email already exists.");
            break;
        case 500:
          setError("Internal Server Error: Please try again later.");
          break;
        default:
          setError("An unexpected error occurred. Please try again.");
      }

      resetForm();
    } catch (err) {
      if (!err.response) {
        setError("Network error: Please check your internet connection.");
      } else {
        setError("An unexpected error occurred. Please try again.");
      }
      resetForm();
    }
  };

  return (
    <div style={styles.container}>
      <h2 style={styles.title}>Create Theater Owner</h2>
      {message && <p style={styles.successMessage}>{message}</p>}
      {error && <p style={styles.errorMessage}>{error}</p>}
      <form onSubmit={handleSubmit} style={styles.form}>
        <div style={styles.formGroup}>
          <label style={styles.label}>Username</label>
          <input
            type="text"
            name="username"
            value={theaterOwner.username}
            onChange={handleChange}
            required
            style={styles.input}
          />
        </div>
        <div style={styles.formGroup}>
          <label style={styles.label}>Password</label>
          <input
            type="password"
            name="password"
            value={theaterOwner.password}
            onChange={handleChange}
            required
            style={styles.input}
          />
        </div>
        <div style={styles.formGroup}>
          <label style={styles.label}>Confirm Password</label>
          <input
            type="password"
            value={confirmPassword}
            onChange={handleConfirmPasswordChange}
            required
            style={styles.input}
          />
        </div>
        <div style={styles.formGroup}>
          <label style={styles.label}>Age</label>
          <input
            type="number"
            name="age"
            value={theaterOwner.age}
            onChange={handleChange}
            required
            style={styles.input}
            min="18"
            max="100"
          />
        </div>
        <div style={styles.formGroup}>
          <label style={styles.label}>Gender</label>
          <select
            name="gender"
            value={theaterOwner.gender}
            onChange={handleChange}
            required
            style={styles.input}
          >
            <option value="">Select Gender</option>
            <option value="MALE">Male</option>
            <option value="FEMALE">Female</option>
            <option value="OTHER">Other</option>
          </select>
        </div>
        <div style={styles.formGroup}>
          <label style={styles.label}>Email</label>
          <input
            type="email"
            name="email"
            value={theaterOwner.email}
            onChange={handleChange}
            required
            style={styles.input}
          />
        </div>
        <button type="submit" style={styles.submitButton}>
          Create
        </button>
      </form>
    </div>
  );
};

const styles = {
  container: {
    padding: "40px",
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

export default CreateTheaterOwner;

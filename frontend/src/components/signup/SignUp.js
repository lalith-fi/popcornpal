import React, { useState } from "react";
import api from "../../services/api";
import { useNavigate } from "react-router-dom";
import "./SignUp.css";

const SignUp = () => {
  const navigate = useNavigate();
  const [formData, setFormData] = useState({
    username: "",
    email: "",
    password: "",
    confirmPassword: "",
    age: "",
    gender: "",
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (formData.password !== formData.confirmPassword) {
      alert("Passwords do not match!");
      return;
    }

    try {
      const response = await api.post("/users/register", {
        username: formData.username,
        email: formData.email,
        password: formData.password,
        age: formData.age,
        role: "USER",
        gender: formData.gender,
      });

      console.log("User Data Submitted:", response.data);
      navigate("/user-dashboard");
      alert("User registered successfully!");
    } catch (error) {
      if (error.response && error.response.status === 409) {
        console.error("Error registering user - Conflict:", error.response.data);
        alert("User already exists. Please try logging in or use a different username.");
        navigate("/login");
      } else {
        console.error("Error registering user:", error);
        alert("Failed to register user. Please try again.");
        navigate("/signup");
      }
    }
  };

  return (
    <div className="signup-page">
      <header className="signup-header">
        <h1 className="signup-logo">Popcorn Pal</h1>
      </header>
      <div className="signup-container">
        <div className="signup-info">
          <h2>Sign Up for Popcorn Pal</h2>
          <p>Create an account to book tickets for your favorite movies and enjoy exclusive features!</p>
        </div>
        <form onSubmit={handleSubmit} className="signup-form">
          <div className="input-group">
            <label>Username:</label>
            <input
              type="text"
              name="username"
              value={formData.username}
              onChange={handleChange}
              required
            />
          </div>
          <div className="input-group">
            <label>Email:</label>
            <input
              type="email"
              name="email"
              value={formData.email}
              onChange={handleChange}
              required
            />
          </div>
          <div className="input-group">
            <label>Password:</label>
            <input
              type="password"
              name="password"
              value={formData.password}
              onChange={handleChange}
              required
              minLength={6}
            />
          </div>
          <div className="input-group">
            <label>Confirm Password:</label>
            <input
              type="password"
              name="confirmPassword"
              value={formData.confirmPassword}
              onChange={handleChange}
              required
              minLength={6}
            />
          </div>
          <div className="input-group">
            <label>Age:</label>
            <input
              type="number"
              name="age"
              value={formData.age}
              onChange={handleChange}
              required
              min={18}
              max={100}
            />
          </div>
          <div className="input-group">
            <label>Gender:</label>
            <select
              name="gender"
              value={formData.gender}
              onChange={handleChange}
              required
            >
              <option value="">Select</option>
              <option value="MALE">Male</option>
              <option value="FEMALE">Female</option>
              <option value="OTHER">Other</option>
            </select>
          </div>
          <button type="submit" className="signup-submit-button">
            Sign Up
          </button>
        </form>
      </div>
    </div>
  );
};

export default SignUp;

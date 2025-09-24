import React, { useState, useContext } from 'react';
import { AuthContext } from '../../context/AuthContext';
import { useNavigate } from 'react-router-dom';
import './Login.css';

const Login = () => {
  const { login, error } = useContext(AuthContext); // Use AuthContext
  const [credentials, setCredentials] = useState({
    username: '',
    password: '',
    role: '',
  });
  const navigate = useNavigate();

  const handleChange = (e) => {
    setCredentials({ ...credentials, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      // Attempt to log in the user
      await login(credentials);

      // Role-based navigation after successful login
      if (credentials.role === 'ADMIN') {
        navigate('/admin-dashboard');
      } else if (credentials.role === 'USER') {
        navigate('/user-dashboard');
      }else{
        navigate('/owner-dashboard');
      }
    } catch (err) {
      console.error('Login failed:', err);
      if (err.response?.status === 401) {
        alert('Unauthorized! Invalid username, password, or role.');
      } else {
        alert('Failed to log in. Please try again.');
      }
    }
  };

  return (
    <div className="login-page">
      <header className="login-header">
        <h1 className="login-logo"> </h1>
      </header>
      <main className="login-container">
        <div className="login-info">
          <h2>Welcome Back!</h2>
          <p>Login to book tickets for your favorite movies and enjoy seamless access to all features.</p>
        </div>
        <form className="login-form" onSubmit={handleSubmit}>
          <h2>Login</h2>
          <input
            type="text"
            name="username"
            placeholder="Username"
            value={credentials.username}
            onChange={handleChange}
            className="login-input"
          />
          <input
            type="password"
            name="password"
            placeholder="Password"
            value={credentials.password}
            onChange={handleChange}
            className="login-input"
          />
          <select
            name="role"
            value={credentials.role}
            onChange={handleChange}
            required
            className="login-select"
          >
            <option value="" disabled>
              Select Role
            </option>
            <option value="ADMIN">Admin</option>
            <option value="USER">User</option>
            <option value="OWNER">Theater Owner</option>
          </select>
          <button type="submit" className="login-button">
            Login
          </button>
          {error && <p className="login-error">{error}</p>}
        </form>
      </main>
    </div>
  );
};

export default Login;

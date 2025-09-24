import React, { createContext, useState, useEffect } from 'react';
import api from '../services/api';

export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [auth, setAuth] = useState({
    token: localStorage.getItem('token') || null,
    role: localStorage.getItem('role') || null,
  });
  const [error, setError] = useState(null);

  const saveAuth = (token, role) => {
    setAuth({ token, role });
    localStorage.setItem('token', token);
    localStorage.setItem('role', role);
    api.defaults.headers.common['Authorization'] = `Bearer ${token}`;
  };

  const login = async (credentials) => {
    try {
      const response = await api.post('/users/login', credentials);
      saveAuth(response.data.authToken, response.data.role);
      setError(null); // Clear any previous errors
    } catch (error) {
      if (error.response) {
        // Handle specific HTTP status codes
        if (error.response.status === 401) {
          setError('Unauthorized: Invalid username, password, or role.');
        } else if (error.response.status === 400) {
          setError('Bad Request: Please check the input fields.');
        } else if (error.response.status === 404) {
          setError('Not Found: The user or service was not found.');
        } else {
          setError(error.response?.data?.message || 'An error occurred. Please try again.');
        }
      } else {
        setError('Network error: Please check your internet connection.');
      }
    }
  };

  const logout = () => {
    setAuth({ token: null, role: null });
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    delete api.defaults.headers.common['Authorization'];
  };

  useEffect(() => {
    if (auth.token) {
      api.defaults.headers.common['Authorization'] = `Bearer ${auth.token}`;
    }
  }, [auth.token]);

  return (
    <AuthContext.Provider value={{ auth, login, logout, error }}>
      {children}
    </AuthContext.Provider>
  );
};

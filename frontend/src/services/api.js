import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080', // Ensure this matches your backend's URL and port
});

api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Basic ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error) // Add error handling for the request interceptor
);

api.interceptors.response.use(
  (response) => response, // Pass through successful responses
  (error) => {
    // You can handle global API errors here (e.g., token expiration, 401 errors)
    if (error.response) {
      if (error.response.status === 401) {
        // Optional: Handle token expiration (unauthorized)
        console.error("Unauthorized. Redirecting to login...");
        // Redirect to login or handle logout logic
      }
    }
    return Promise.reject(error); // Pass through error to component
  }
);


export default api;

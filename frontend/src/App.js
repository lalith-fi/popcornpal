import React, { useState, useEffect } from "react";
import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import Login from "./components/Login/Login";
import AdminDashboard from "./components/Admin/AdminDashboard";
import OwnerDashboard from "./components/Owner/OwnerDashboard";
import UserDashboard from "./components/User/UserDashboard";
import SeatSelection from "./components/SeatSelection";
import BookingSummary from "./components/BookingSummary";
import BookingConfirmation from "./components/BookingConfirmation";
import HomePage from "./components/Home/Home";
import SignUp from "./components/signup/SignUp";
import ProtectedRoute from "./components/Shared/ProtectedRoute";
import AddMovie from "./components/AddMovies/AddMovies";
import Navbar from "./components/NavBar/NavBar";
import MovieShows from "./components/MovieShows";
import AddTheaterOwner from "./components/AddTheaterOwner/AddTheaterOwner";
import AddTheater from "./components/AddTheater/AddTheater";
import AddShow from "./components/AddShow/AddShow";
import AddTheaterSeat from "./components/AddTheaterSeat/AddTheaterSeat";
import Profile from "./components/User/Profile";

const App = () => {
  const [selectedSeats, setSelectedSeats] = useState([]);
  const [ticketDetails, setTicketDetails] = useState(null);
  useEffect(() => {
    // Apply global styles for body or html elements
    document.body.style.margin = '0';
    document.body.style.padding = '0';
    document.body.style.fontFamily = 'Arial, sans-serif';
    document.body.style.backgroundColor = '#f4f4f4';
  }, []);
  return (
    <Router>
      <Navbar />
      {/* <Header /> */}
      <Routes>
        <Route path="/" element={<HomePage />} />
        <Route path="/signup" element={<SignUp />} />
        <Route path="/login" element={<Login />} />
        <Route path="/admin-dashboard" element={     
          <ProtectedRoute role="ADMIN">
              <AdminDashboard />
          </ProtectedRoute>
          } 
        />
        <Route path="/add-movies" element={     
          <ProtectedRoute role="ADMIN">
              <AddMovie />
          </ProtectedRoute>
          } 
        />
        <Route path="/add-theater-owner" element={     
          <ProtectedRoute role="ADMIN">
              < AddTheaterOwner/>
          </ProtectedRoute>
          } 
        />

        <Route path="/add-theater" element={     
          <ProtectedRoute role="OWNER">
              <AddTheater/>
          </ProtectedRoute>
          } 
        />

        <Route path="/add-show" element={     
          <ProtectedRoute role="OWNER">
              <AddShow/>
          </ProtectedRoute>
          } 
        /> 

        <Route path="/add-theater-seat" element={     
          <ProtectedRoute role="OWNER">
              <AddTheaterSeat/>
          </ProtectedRoute>
          } 
        />  

        <Route path="/owner-dashboard" element={<OwnerDashboard />} />
        <Route path="/user-dashboard" element={
          <ProtectedRoute role="USER">
            <UserDashboard />
          </ProtectedRoute>
          } />
        <Route
          path="/movies/show/:showId"
          element={
            <SeatSelection onSeatsSelected={(seats) => setSelectedSeats(seats)} />
          }
        />
        <Route
          path="/summary"
          element={
            <BookingSummary
              selectedSeats={selectedSeats}
              onConfirm={(details) => setTicketDetails(details)}
            />
          }
        />
        <Route
          path="/confirmation"
          element={
            <BookingConfirmation
              ticketDetails={ticketDetails}
              onNewBooking={() => setSelectedSeats([])}
            />
          }
        />
        <Route path="/movies/shows/:movieId" element={<MovieShows />} />
        <Route path="/profile" element={<Profile />} />
      </Routes>
    </Router>
  );
};

export default App;




import React, { useEffect, useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { Paper, Typography, Button, Box, Divider } from "@mui/material";
import CheckCircleOutlineIcon from "@mui/icons-material/CheckCircleOutline";
import api from "../services/api";

const BookingConfirmation = () => {
  const { state } = useLocation();
  const navigate = useNavigate();

  const [confirmationDetails, setConfirmationDetails] = useState(null);

  const { selectedSeats, showDetails } = state || {};

  useEffect(() => {
    if (!state || !selectedSeats || !showDetails) {
      console.error("Missing required data in state:", state);
      navigate("/");
      return;
    }

    const finalizeBooking = async () => {
      try {
        const response = await api.post("/tickets/book", {
          showId: showDetails.showId,
          requestedSeatIds: selectedSeats.map((seat) => seat.id),
        });
        setConfirmationDetails(response.data);
      } catch (error) {
        console.error("Failed to finalize booking:", error);
        if (error.response?.status === 401) {
          console.error("User is not authorized. Redirecting to login.");
          navigate("/login");
        }
      }
    };

    finalizeBooking();
  }, [state, selectedSeats, showDetails, navigate]);

  const getSeatNumbers = () => {
    if (!confirmationDetails) return "";

    const seatIds = confirmationDetails.bookedSeats
      .split(",")
      .map((id) => parseInt(id, 10));

    return seatIds
      .map((id) => {
        const seat = showDetails.seats.find((s) => s.id === id);
        return seat ? seat.seatNo : `Unknown Seat (${id})`;
      })
      .join(", ");
  };

  const handleBookAnotherTicket = () => {
    navigate(`/movies/shows/${showDetails.showId}`);
  };

  const handleReturnToDashboard = () => {
    navigate("/user-dashboard");
  };

  if (!confirmationDetails) {
    return (
      <Box display="flex" justifyContent="center" mt={4}>
        <Typography>Loading...</Typography>
      </Box>
    );
  }

  return (
    <Box display="flex" justifyContent="center" alignItems="center" mt={4}>
      <Paper
        elevation={3}
        style={{
          padding: "2rem",
          maxWidth: "600px",
          width: "100%",
          borderRadius: "10px",
        }}
      >
        <Box textAlign="center" mb={3}>
          <CheckCircleOutlineIcon
            style={{ fontSize: "3rem", color: "#4caf50" }}
          />
          <Typography variant="h4" gutterBottom>
            Booking Confirmed!
          </Typography>
        </Box>
        <Divider />
        <Box mt={3}>
          <Typography variant="h6">Booking Details</Typography>
          <Typography>
            <strong>Movie:</strong> {confirmationDetails.movieName}
          </Typography>
          <Typography>
            <strong>Theater:</strong> {confirmationDetails.theaterName}
          </Typography>
          <Typography>
            <strong>Address:</strong> {confirmationDetails.address}
          </Typography>
          <Typography>
            <strong>Date:</strong> {showDetails.showDate}
          </Typography>
          <Typography>
            <strong>Time:</strong> {showDetails.showTime}
          </Typography>
          <Typography>
            <strong>Seats:</strong> {getSeatNumbers()}
          </Typography>
          <Typography>
            <strong>Total Price:</strong> ${confirmationDetails.totalPrice}
          </Typography>
        </Box>
        <Box mt={3} display="flex" justifyContent="center" gap="1rem">
          <Button
            variant="contained"
            color="primary"
            onClick={handleBookAnotherTicket}
          >
            Book Another Ticket
          </Button>
          <Button
            variant="outlined"
            color="secondary"
            onClick={handleReturnToDashboard}
          >
            Return to Dashboard
          </Button>
        </Box>
      </Paper>
    </Box>
  );
};

export default BookingConfirmation;

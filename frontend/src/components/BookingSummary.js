import React from "react";
import { useNavigate, useLocation } from "react-router-dom";
import { Paper, Typography, Button, Box, Divider } from "@mui/material";

const BookingSummary = () => {
  const navigate = useNavigate();
  const { state } = useLocation();
  const { selectedSeats, showDetails } = state || {};

  if (!selectedSeats || !showDetails) {
    return (
      <Box display="flex" justifyContent="center" mt={4}>
        <Typography color="error" align="center">
          No booking data available. Please select your seats again.
        </Typography>
      </Box>
    );
  }

  const handleConfirmBooking = () => {
    navigate("/confirmation", { state: { selectedSeats, showDetails } });
  };

  const handleBack = () => {
    if (window.history.length > 1) {
      navigate(-1); // Navigate to the previous page
    } else {
      navigate("/user-dashboard"); // Fallback to dashboard
    }
  };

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
          <Typography variant="h5" gutterBottom>
            Booking Summary
          </Typography>
          <Divider style={{ margin: "1rem 0" }} />
        </Box>
        <Box>
          <Typography variant="subtitle1" gutterBottom>
            <strong>Movie:</strong> {showDetails.movieName}
          </Typography>
          <Typography variant="subtitle1" gutterBottom>
            <strong>Theater:</strong> {showDetails.theaterName}
          </Typography>
          <Typography variant="subtitle1" gutterBottom>
            <strong>Address:</strong> {showDetails.theaterAddress}
          </Typography>
          <Typography variant="subtitle1" gutterBottom>
            <strong>Date:</strong> {showDetails.showDate}
          </Typography>
          <Typography variant="subtitle1" gutterBottom>
            <strong>Time:</strong> {showDetails.showTime}
          </Typography>
          <Typography variant="subtitle1" gutterBottom>
            <strong>Seats:</strong> {selectedSeats.map((s) => s.seatNo).join(", ")}
          </Typography>
          <Typography variant="h6" gutterBottom style={{ fontWeight: "bold", marginTop: "1rem" }}>
            Total Price: $
            {selectedSeats.reduce((total, seat) => total + seat.price, 0)}
          </Typography>
        </Box>
        <Box mt={3} display="flex" justifyContent="center" gap="1rem">
          <Button
            variant="contained"
            color="primary"
            onClick={handleConfirmBooking}
          >
            Confirm Booking
          </Button>
          <Button
            variant="outlined"
            color="secondary"
            onClick={handleBack}
          >
            Back
          </Button>
        </Box>
      </Paper>
    </Box>
  );
};

export default BookingSummary;

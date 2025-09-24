import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import axios from "axios";
import "./SeatSelection.css";

const SeatSelection = ({ onSeatsSelected }) => {
  const { showId } = useParams();
  const navigate = useNavigate();
  const [showDetails, setShowDetails] = useState(null);
  const [selectedSeats, setSelectedSeats] = useState([]);

  useEffect(() => {
    const fetchShowDetails = async () => {
      try {
        const response = await axios.get(`http://localhost:8080/show/${showId}`);
        setShowDetails(response.data);
      } catch (error) {
        console.error("Error fetching show details:", error);
      }
    };

    fetchShowDetails();
  }, [showId]);

  const toggleSeatSelection = (seat) => {
    setSelectedSeats((prev) =>
      prev.some((s) => s.id === seat.id)
        ? prev.filter((s) => s.id !== seat.id)
        : [...prev, seat]
    );
  };

  const handleProceed = () => {
    onSeatsSelected(selectedSeats);
    navigate("/summary", { state: { selectedSeats, showDetails } });
  };

  const handleBack = () => {
    navigate(-1); // Navigate to the previous page
  };

  return (
    <div className="seat-selection-container">
      <h4>{showDetails?.movieName || "Loading..."}</h4>
      <p className="subheading">{showDetails?.theaterName}</p>
      <p className="subheading">{showDetails?.showDate}</p>
      <p className="subheading">{showDetails?.showTime}</p>
      <div className="seats-grid">
        {showDetails?.seats?.map((seat) => (
          <button
            key={seat.id}
            className={`seat-button ${
              seat.isAvailable
                ? selectedSeats.some((s) => s.id === seat.id)
                  ? "success"
                  : "primary"
                : "error"
            }`}
            disabled={!seat.isAvailable}
            onClick={() => toggleSeatSelection(seat)}
          >
            {seat.seatNo} <br /> {seat.seatType}
          </button>
        ))}
      </div>
      <div className="selected-seats">
        {selectedSeats.length > 0 && (
          <div>
            <strong>Selected Seats:</strong> <br />
            {selectedSeats.map((s) => `${s.seatNo} (${s.seatType})`).join(", ")}
          </div>
        )}
      </div>
      <div className="buttons-container">
        <button className="back-button" onClick={handleBack}>
          Back
        </button>
        <button
          className="proceed-button"
          onClick={handleProceed}
          disabled={!selectedSeats.length}
        >
          Proceed
        </button>
      </div>
    </div>
  );
};

export default SeatSelection;

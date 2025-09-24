import React, { useEffect, useState } from 'react';
import api from "../../services/api";
import './Profile.css'; // Import the CSS file for styling

const Profile = () => {
  const [tickets, setTickets] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [message, setMessage] = useState(null); // For success or cancellation messages

  // Fetch tickets on component mount
  useEffect(() => {
    const fetchTickets = async () => {
      try {
        const response = await api.get(`/tickets/user`);
        setTickets(response.data);
      } catch (err) {
        if (err.response?.status === 404) {
          // Handle 404: No tickets were booked
          setTickets([]); // Ensure the tickets list is empty
        } else {
          setError(err.response?.data?.message || 'Error fetching tickets');
        }
      } finally {
        setLoading(false);
      }
    };

    fetchTickets();
  }, []);

  // Cancel ticket function
  const cancelTicket = async (ticketId) => {
    // Ask for confirmation
    const confirmed = window.confirm("Are you sure you want to cancel this ticket?");
    if (!confirmed) {
      return; // Exit if user cancels
    }

    try {
      await api.delete(`/tickets/cancel/${ticketId}`);
      setMessage(`Ticket with ID ${ticketId} canceled successfully.`);
      // Remove the canceled ticket from the state
      setTickets((prevTickets) => prevTickets.filter((ticket) => ticket.ticketId !== ticketId));
    } catch (err) {
      setError(err.response?.data?.message || `Failed to cancel ticket with ID ${ticketId}`);
    }
  };

  return (
    <div className="profile-container">
      <div>
        <h2 className="tickets-header">Booked Tickets</h2>
        {message && <p className="success-message">{message}</p>}
        {loading ? (
          <p>Loading tickets...</p>
        ) : error ? (
          <p className="error-message">{error}</p>
        ) : tickets.length === 0 ? (
          <p className="no-tickets-message">No tickets were booked.</p>
        ) : (
          <div className="tickets-container">
            {tickets.map((ticket) => (
              <div key={ticket.ticketId} className="ticket-card">
                <p>
                  <strong>Movie:</strong> {ticket.movieName}
                </p>
                <p>
                  <strong>Theater:</strong> {ticket.theaterName}
                </p>
                <p>
                  <strong>Address:</strong> {ticket.address}
                </p>
                <p>
                  <strong>Date:</strong> {ticket.date}
                </p>
                <p>
                  <strong>Time:</strong> {ticket.time}
                </p>
                <p>
                  <strong>Seats:</strong> {ticket.bookedSeats}
                </p>
                <p>
                  <strong>Total Price:</strong> ${ticket.totalPrice}
                </p>
                <button
                  className="cancel-button"
                  onClick={() => cancelTicket(ticket.ticketId)}
                >
                  Cancel Ticket
                </button>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

export default Profile;

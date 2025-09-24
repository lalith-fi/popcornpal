import React from "react";
import { Link } from "react-router-dom";

const HomePage = () => {
  const posterImages = [
    "/Img/Pushpa-2-–-The-Rule.jpg",
    "/Img/Avatar-2.jpeg",
    "/Img/Spider-Man-No-Way-Home.jpeg",
    "/Img/avenger.jpg",
    "/Img/Top-Gun-Maverick.jpg",
    "/Img/Duniyadari_poster.jpg",
    "/Img/shaw.jpeg",
    "/Img/Founder.jpeg",
    "/Img/the-pursuit-of-happyness.jpg",
    "/Img/cool-kgf-chapter-2.jpg",
    "/Img/wolf.jpg",
    "/Img/batman.jpg",


  ];

  return (
    <div style={styles.container}>
      <header style={styles.header}>
        <h1 style={styles.logo}> </h1>
      </header>
      <main style={styles.mainContent}>
        <div style={styles.posterGrid}>
          {posterImages.map((image, index) => (
            <div key={index} style={styles.poster}>
              <img
                src={image}
                alt={`Movie Poster ${index + 1}`}
                style={styles.posterImage}
              />
            </div>
          ))}
        </div>
        <div style={styles.overlay}>
          <h1 style={styles.heading}>Welcome to Popcorn Pal 🍿</h1>
          <p style={styles.subheading}>
            Book tickets for your favorite movies in just a few clicks!
          </p>
          <div style={styles.buttonContainer}>
            <Link to="/login">
              <button style={styles.button}>Login</button>
            </Link>
            <Link to="/signup">
              <button style={{ ...styles.button, ...styles.secondaryButton }}>
                Sign Up
              </button>
            </Link>
          </div>
        </div>
      </main>
    </div>
  );
};

const styles = {
  container: {
    display: "flex",
    flexDirection: "column",
    alignItems: "center",
    height: "100vh",
    width: "100vw",
    backgroundImage: "url('https://source.unsplash.com/1920x1080/?cinema,movies')",
    backgroundSize: "cover",
    backgroundPosition: "center",
    backgroundRepeat: "no-repeat",
    color: "#e0e0e0",
    fontFamily: "'Poppins', sans-serif",
  },
  header: {
    width: "100%",
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    backgroundColor: "#00598D",
    padding: "20px",
    boxShadow: "0px 4px 8px rgba(0, 0, 0, 0.3)",
  },
  logo: {
    fontSize: "2.2rem",
    fontWeight: "bold",
    color: "#ffffff",
    textShadow: "0px 3px 6px rgba(0, 0, 0, 0.5)",
  },
  mainContent: {
    display: "flex",
    flexDirection: "column",
    justifyContent: "flex-start",
    alignItems: "center",
    width: "100%",
    height: "calc(100vh - 80px)", // Exclude header height
    position: "relative",
  },
  posterGrid: {
    display: "grid",
    gridTemplateColumns: "repeat(auto-fit, minmax(180px, 1fr))",
    gap: "15px",
    marginTop: "20px",
    maxWidth: "90%",
    zIndex: 1,
  },
  poster: {
    backgroundColor: "#1f1f1f",
    padding: "5px",
    borderRadius: "8px",
    boxShadow: "0px 4px 10px rgba(0, 0, 0, 0.3)",
  },
  posterImage: {
    width: "100%",
    height: "250px",
    objectFit: "cover",
    borderRadius: "8px",
  },
  overlay: {
    textAlign: "center",
    backgroundColor: "rgba(31, 31, 31, 0.9)",
    padding: "30px",
    borderRadius: "15px",
    boxShadow: "0px 8px 20px rgba(0, 0, 0, 0.5)",
    position: "absolute",
    top: "25%",
    left: "50%",
    transform: "translate(-50%, 0%)",
    zIndex: 2,
    width: "90%",
    maxWidth: "500px",
  },
  heading: {
    fontSize: "2rem",
    fontWeight: "bold",
    color: "#00598D",
    marginBottom: "15px",
  },
  subheading: {
    fontSize: "1.1rem",
    color: "#e0e0e0",
    marginBottom: "20px",
  },
  buttonContainer: {
    display: "flex",
    justifyContent: "center",
    gap: "10px",
  },
  button: {
    padding: "10px 20px",
    fontSize: "14px",
    backgroundColor: "#00598D",
    color: "#ffffff",
    border: "none",
    borderRadius: "30px",
    cursor: "pointer",
    transition: "all 0.3s ease",
    fontWeight: "bold",
    boxShadow: "0px 4px 10px rgba(0, 89, 141, 0.4)",
  },
  secondaryButton: {
    backgroundColor: "#0095C7",
    color: "#ffffff",
  },
};

export default HomePage;

# PopcornPal - Movie Booking Application

PopcornPal is a movie booking application with three roles: **Admin**, **Theater Owner**, and **Users**. It allows admins to manage theaters, theater owners to manage shows and bookings, and users to book tickets for their favorite movies.

## Features

- **Admin**:
  - Manage theater owners and theaters.
  - View and manage users and bookings.
  - Monitor application statistics.

- **Theater Owner**:
  - Add and manage theaters.
  - Create and manage shows.
  - View occupancy and performance statistics.

- **Users**:
  - Browse available movies and theaters.
  - Select seats and book tickets.
  - View booking history.

---

## Installation and Setup

### Prerequisites

- **Backend**:
  - Java (JDK 11 or above)
  - Maven

- **Frontend**:
  - Node.js (version 14 or above)
  - npm (Node Package Manager)

- **Database**:
  - MySQL

---

### Backend Setup

1. **Navigate to the backend directory**:
   ```bash
   cd Backend/popcornpal
2. **Install dependencies**:
    ```bash
   mvn clean install
3. **Configure the database**:
    - Update the application.properties file located in src/main/resources
        ```bash
        spring.datasource.username=your_database_username
        spring.datasource.password=your_database_password
4. **Run the application**:
    ```bash
    mvn spring-boot:run
5. **Backend will start running at**:
    ```bash
    http://localhost:8080
---

### Frontend Setup
1. **Navigate to the frontend directory**:
    ```bash
    cd frontend
2. **Install dependencies**:
    ```bash
    npm install
3. **Start the application:**:
    ```bash
    npm start
4. **Frontend will start running at**:
    ```bash
    http://localhost:3000
---

### Database Setup
1. **Install and run MySQL**:
    - Ensure MySQL is running on your system.
2. **Create the database**:
    ```bash
    CREATE DATABASE popcorn_pal_db;
3. **Verify connection**:
    - Ensure the database username and password in application.properties match your MySQL credentials.
---
# API Endpoints

### Authentication
- **POST** `/login` - Login for all roles  
- **POST** `/register` - User registration  

### Admin
- **GET** `/admin/theaters` - Get all theaters  
- **POST** `/admin/theater-owner` - Create a new theater owner  
- **DELETE** `/admin/movies/:id` - Delete a movie  

### Theater Owner
- **GET** `/theaterOwner/theaterList` - Get a list of theaters  
- **POST** `/theaterOwner/addTheater` - Add a new theater  
- **GET** `/theaterOwner/theaterVsShowCount` - Get theater vs show count  

### Users
- **GET** `/movies` - Get a list of movies  
- **POST** `/booking` - Book a ticket  
- **GET** `/booking/history` - View booking history  



  


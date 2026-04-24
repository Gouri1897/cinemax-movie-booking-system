# CineMax API Documentation

Welcome to the official API documentation for CineMax. Our RESTful API exposes endpoints to interact with the core functionalities of the Movie Booking System, offering standard JSON requests and responses.

## Base URL

In development, the API base URL is:
\`http://localhost:5000/api/v1\`

For production (placeholder):
\`https://api.cinemax.com/v1\`

## Authentication
CineMax uses JSON Web Tokens (JWT) for API authentication. Include the token in an \`Authorization\` header for protected routes:

\`\`\`
Authorization: Bearer <your_jwt_token>
\`\`\`

---

## 1. Authentication Endpoints

### Register a User
- **POST** \`/auth/register\`
- **Description:** Creates a new user account.
- **Request Body:**
  \`\`\`json
  {
    "name": "Jane Doe",
    "email": "jane@example.com",
    "password": "securepassword123"
  }
  \`\`\`
- **Response (201 Created):**
  \`\`\`json
  {
    "success": true,
    "token": "eyJhbGciOiJIUz...",
    "user": {
      "id": "60d0fe4f5311236168a109ca",
      "name": "Jane Doe",
      "role": "user"
    }
  }
  \`\`\`

### Login
- **POST** \`/auth/login\`
- **Description:** Authenticates a user and returns a JWT token.
- **Request Body:**
  \`\`\`json
  {
    "email": "jane@example.com",
    "password": "securepassword123"
  }
  \`\`\`

### Get Current User Profile (Protected)
- **GET** \`/auth/me\`
- **Description:** Retrieves information about the currently authenticated user.

---

## 2. Movies Endpoints

### List Movies
- **GET** \`/movies\`
- **Description:** Fetches a paginated list of movies. Supports query parameters for filtering.
- **Query Parameters:**
  - \`genre\` (e.g., Action, Comedy)
  - \`status\` (e.g., Now Showing, Coming Soon)
  - \`page\` & \`limit\`

### Get Movie Details
- **GET** \`/movies/:id\`
- **Description:** Fetches detailed information about a specific movie, including cast, synopsis, and duration.

---

## 3. Shows Endpoints

### List Shows for a Movie
- **GET** \`/shows/movie/:movieId\`
- **Description:** Returns all scheduled shows/screenings for a given movie. Can be filtered by date.
- **Query Parameters:**
  - \`date\` (YYYY-MM-DD)

### Get Show Details and Seat Layout
- **GET** \`/shows/:id\`
- **Description:** Returns details of a specific show.
- **Response (Partial):** Includes the theatre ID and timings.

---

## 4. Seats Endpoints

### Get Seat Availability
- **GET** \`/seats/show/:showId\`
- **Description:** Returns the layout of seats and their current statuses (available, booked, selected) for a given show.
- **Response (200 OK):**
  \`\`\`json
  {
    "success": true,
    "totalSeats": 100,
    "availableSeats": 65,
    "seatLayout": [
      {
        "row": "A",
        "seats": [
          { "seatNumber": "A1", "status": "booked", "price": 150 },
          { "seatNumber": "A2", "status": "available", "price": 150 }
        ]
      }
    ]
  }
  \`\`\`

---

## 5. Booking Endpoints

### Create a Reservation (Protected)
- **POST** \`/bookings\`
- **Description:** Initiates a booking process. It places a temporary lock/hold on the requested seats.
- **Request Body:**
  \`\`\`json
  {
    "showId": "60d0fe4f5311236168a109cb",
    "seatIds": ["A2", "A3"]
  }
  \`\`\`
- **Response (200 OK):** Returns a \`bookingId\` and the total \`amount\` required to proceed to payment.

### Confirm Booking / Mock Payment (Protected)
- **POST** \`/bookings/:id/pay\`
- **Description:** Completes the transaction and finalizes the seat status from "locked" to "booked".

### Get User Bookings (Protected)
- **GET** \`/bookings/my-bookings\`
- **Description:** Fetches the booking history of the authenticated user.

---

## Error Handling

Standard standard HTTP fallback and status codes are used:
- **400 Bad Request:** Missing parameters or invalid payload.
- **401 Unauthorized:** Invalid or missing JWT token.
- **403 Forbidden:** Valid JWT but inadequate permissions (e.g., standard user trying to access admin routes).
- **404 Not Found:** Resource does not exist.
- **409 Conflict:** E.g., when attempting to book a seat that has already been booked.
- **500 Internal Server Error:** Server-side exceptions.

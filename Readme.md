# VibeCheck: Full-Stack Music Event Discovery & Rating Application

## Project Overview

Develop a full-stack application for discovering music events and submitting ratings. Users can browse artists, explore live events, view community ratings, and contribute their own event ratings through an intuitive, visually engaging interface.

## Technology Stack

### Backend
- Java 21+
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Lombok
- REST API
- Maven

### Frontend
- React
- Material UI (MUI)
- Axios
- Zustand
- React Router

## Project Scope
- **Single-page application** (SPA)
- **No user authentication** required
- **No user accounts** required
- **No Spring Security** integration
- **Responsive design** for mobile and desktop
- **Modern UI** with Material Design
- **Clean code** with proper separation of concerns
- **Error handling** with user-friendly messages
- Anonymous rating submission

## Domain Model

### Entities

**Artist**
- Represents a musician or band
- Fields: artistId, firstname, lastname, description, imageUrl

**Event**
- Represents a live concert
- Fields: eventId, title, location, eventDate, imageUrl
- Relationship: Multiple artists can participate in an event

**Rating**
- Represents a rating and comment for an event
- Fields: ratingId, stars (1-5), comment, createdAt
- Relationship: Multiple ratings per event

### Entity-Relationship Diagram

```mermaid
---
id: e09005e3-4e1e-4c13-a1e8-dd2ef5f241ff
---
erDiagram
    ARTIST {
        Long artistId
        String firstname
        String lastname
        String description
        String imageUrl
    }
    EVENT {
        Long eventId
        String title
        String location
        LocalDate eventDate
        String imageUrl
    }
    RATING {
        Long ratingId
        Integer stars
        String comment
        LocalDateTime createdAt
    }

    ARTIST }o--o{ EVENT : participates_in
    EVENT ||--o{ RATING : has
```

## Backend Requirements

### Database & ORM
- Create Spring Data JPA mappings for all entities
- Implement all relationships correctly with proper JPA annotations
- Auto-generate all IDs at the database level
- Store images as URLs only
- Seed PostgreSQL database with provided JSON files

### Architecture & Code Organization
- **REST Controllers** - HTTP request handling
- **Service Layer** - Business logic encapsulation
- **Repository Layer** - Data access using Spring Data JPA
- **DTOs** - Request/Response objects (no direct entity exposure)
- **Exception Handling** - Appropriate HTTP status codes

### Features
- Pagination support for event listings
- Filtering events by artist
- Sorting events (by date, location, title, average rating)
- Average rating calculation per event

## REST API Specification

### Artist Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/artists` | List all artists |
| GET | `/api/v1/artists/{artistId}` | Get artist details by ID |

### Event Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/events` | List all events with pagination |
| GET | `/api/v1/events/{eventId}` | Get event details by ID |
| GET | `/api/v1/events/artist/{artistId}` | List events by specific artist |

### Rating Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/ratings/event/{eventId}` | Get all ratings for an event |
| POST | `/api/v1/ratings/event/{eventId}` | Submit a new rating for an event |

### Response Format Guidelines
- Use appropriate HTTP status codes (200, 201, 400, 404, 500)
- Include error messages in responses for validation failures
- Return structured JSON responses

## Frontend Requirements

### User Stories

#### US-1: Browse Artists
**As a** music fan  
**I want to** view a list of all artists with their information  
**So that** I can discover musicians and bands

**Acceptance Criteria:**
- Display list of all artists with name, description, and image
- Show artist image with fallback/placeholder
- Responsive grid layout using Material UI Grid
- Click on artist to view their events

#### US-2: Explore Events
**As a** event attendee  
**I want to** browse upcoming events  
**So that** I can discover concerts to attend

**Acceptance Criteria:**
- Display paginated list of events
- Show event image, title, date, location, and average rating
- Filter events by artist
- Sort by date, location, title, or average rating
- Responsive card-based layout

#### US-3: View Event Details & Ratings
**As a** music enthusiast  
**I want to** see details about a specific event and all submitted ratings  
**So that** I can make informed decisions about attending

**Acceptance Criteria:**
- Display full event information
- Show list of all participating artists
- Show all ratings/reviews for the event
- Display average rating prominently
- Show individual rating stars and comments

#### US-4: Submit Event Rating
**As a** event attendee  
**I want to** rate an event and leave a comment  
**So that** I can share my experience with other users

**Acceptance Criteria:**
- Provide star rating input (1-5 stars using MUI Rating component)
- Provide comment text field
- Submit button to post the rating
- Show loading state during submission
- Display success/error feedback
- Automatically refresh ratings list after successful submission
- Clear form after successful submission

### Required Views

1. **Artist Overview Page** - List of all artists
2. **Event Overview Page** - List of all events with filtering/sorting
3. **Event Detail Page** - Single event with artists and ratings
4. **Rating Form** - Inline or modal form for submitting ratings

### MUI Components (Minimum Requirements)

- **AppBar** - Navigation header
- **Card** - Event and artist cards
- **CardMedia** - Image containers
- **Grid** - Responsive layout
- **Typography** - Text styling
- **TextField** - Comment input
- **Button** - Action triggers
- **Rating** - Star rating input

### Frontend Features

- REST API integration using Axios
- State management with Zustand
- Routing with React Router
- Data loading from backend with loading indicators
- Error handling with user-friendly messages
- Event filtering by artist
- Event sorting (date, location, title, average rating)
- Controlled form inputs for ratings
- Responsive design for mobile and desktop
- Clean, professional UI with Material Design principles

### Performance & UX
- Pagination for large event lists
- Optimized image loading
- Smooth transitions and animations
- Accessible component interactions


## Success Criteria

- ✅ All REST endpoints implemented and tested
- ✅ Full CRUD operations via proper HTTP methods
- ✅ All user stories implemented and working
- ✅ Database correctly seeded with JSON data
- ✅ Responsive UI on mobile and desktop
- ✅ Error handling on both frontend and backend
- ✅ Clean code with proper separation of concerns

---

**Good luck and enjoy building VibeCheck! 🎵🔥**

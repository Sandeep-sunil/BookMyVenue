
# Module C – Search and Discovery
## Member 3 – BookMyVenue

### 1. Module Overview

This module allows customers to discover approved venues,
apply search filters, sort and paginate results, save
favourites and submit verified reviews.

### 2. Database Tables

#### 2.1 Favourites

| Column | Type | Constraints |
|---|---|---|
| customer_id | BIGINT | PK, FK, NOT NULL |
| venue_id | BIGINT | PK, FK, NOT NULL |
| created_at | TIMESTAMP | NOT NULL |

Primary key: (customer_id, venue_id)

Foreign keys:
- customer_id references users(id)
- venue_id references venues(id)

Delete rule: CASCADE for dependent favourite rows.

#### 2.2 Reviews

| Column | Type | Constraints |
|---|---|---|
| id | BIGINT | PK |
| booking_id | BIGINT | FK, UNIQUE, NOT NULL |
| customer_id | BIGINT | FK, NOT NULL |
| venue_id | BIGINT | FK, NOT NULL |
| rating | SMALLINT | CHECK (rating BETWEEN 1 AND 5) |
| comment | VARCHAR(1000) | NULL |
| moderation_status | VARCHAR(20) | NOT NULL |
| created_at | TIMESTAMP | NOT NULL |

Foreign keys:
- booking_id references bookings(id)
- customer_id references users(id)
- venue_id references venues(id)

Delete rule: Restrict deletion of referenced bookings and
venues; preserve review records for moderation.

### 3. Relationships

- Users to Favourites: One-to-Many.
- Venues to Favourites: One-to-Many.
- Users to Venues through Favourites: Many-to-Many.
- Bookings to Reviews: One-to-Zero-or-One.
- Venues to Reviews: One-to-Many.
- Users to Reviews: One-to-Many.

### 4. Search API

GET /api/v1/venues

Query parameters:
- keyword
- city
- category
- minCapacity
- maxPrice
- minRating
- facilityIds
- sort
- page
- size

Only approved and active venues are returned.

Pagination:
- Default page = 0.
- Default size = 10.
- Maximum size = 50.
- Use LIMIT and OFFSET.
- Validate sort against an allowlist.

### 5. Other API Endpoints

GET /api/v1/venues/{id}/reviews
GET /api/v1/customers/me/favourites
POST /api/v1/customers/me/favourites/{venueId}
DELETE /api/v1/customers/me/favourites/{venueId}
POST /api/v1/bookings/{bookingId}/review

### 6. Pages

1. Explore Venues
2. Venue Details and Reviews
3. My Favourites
4. Write a Review

### 7. Indexes

- venues(status, city)
- venues(category)
- venues(base_price)
- reviews(venue_id)
- reviews(customer_id)
- favourites(venue_id)

The favourites primary key already indexes customer_id
and venue_id together.

### 8. Tricky Business Rule

Only the authenticated customer who owns a booking
with COMPLETED status can submit a review.

The backend verifies booking ownership, completion status,
venue association and duplicate review existence before
saving. A unique constraint on booking_id prevents
multiple reviews for one booking.

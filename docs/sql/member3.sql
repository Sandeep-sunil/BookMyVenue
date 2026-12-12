
-- ============================================
-- BOOKMYVENUE - DAY 6
-- MEMBER 3: SEARCH AND DISCOVERY
-- ============================================

-- 1. STUB TABLES
-- For independent practice only.
-- These tables belong to other team members.

CREATE TABLE users (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL
);

CREATE TABLE venues (
    id BIGINT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    city VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    capacity INTEGER NOT NULL,
    base_price BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE bookings (
    id BIGINT PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES users(id),
    venue_id BIGINT NOT NULL REFERENCES venues(id),
    status VARCHAR(30) NOT NULL
);


-- ============================================
-- 2. YOUR TABLE: FAVOURITES
-- ============================================

CREATE TABLE favourites (
    customer_id BIGINT NOT NULL
        REFERENCES users(id) ON DELETE CASCADE,

    venue_id BIGINT NOT NULL
        REFERENCES venues(id) ON DELETE CASCADE,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (customer_id, venue_id)
);


-- ============================================
-- 3. YOUR TABLE: REVIEWS
-- ============================================

CREATE TABLE reviews (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    booking_id BIGINT NOT NULL UNIQUE
        REFERENCES bookings(id) ON DELETE RESTRICT,

    customer_id BIGINT NOT NULL
        REFERENCES users(id) ON DELETE RESTRICT,

    venue_id BIGINT NOT NULL
        REFERENCES venues(id) ON DELETE RESTRICT,

    rating SMALLINT NOT NULL
        CHECK (rating BETWEEN 1 AND 5),

    comment VARCHAR(1000),

    moderation_status VARCHAR(20) NOT NULL
        DEFAULT 'PUBLISHED'
        CHECK (moderation_status IN
            ('PUBLISHED', 'PENDING', 'HIDDEN')),

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);


-- ============================================
-- 4. INSERT SAMPLE USERS
-- ============================================

INSERT INTO users (id, name, email) VALUES
(1, 'Anjali', 'anjali@gmail.com'),
(2, 'Rahul', 'rahul@gmail.com'),
(3, 'Arun', 'arun@gmail.com');


-- ============================================
-- 5. INSERT SAMPLE VENUES
-- ============================================

INSERT INTO venues
(id, name, city, category, capacity, base_price, status, is_active)
VALUES
(101, 'Grand Palace Hall', 'Kottayam',
 'AUDITORIUM', 500, 2500, 'APPROVED', TRUE),

(102, 'City Auditorium', 'Ernakulam',
 'AUDITORIUM', 800, 3000, 'APPROVED', TRUE),

(103, 'Tech Conference Room', 'Kochi',
 'CONFERENCE_ROOM', 100, 1500, 'APPROVED', TRUE),

(104, 'Royal Wedding Hall', 'Kottayam',
 'WEDDING_HALL', 1000, 5000, 'PENDING_REVIEW', TRUE);


-- ============================================
-- 6. INSERT SAMPLE BOOKINGS
-- ============================================

INSERT INTO bookings
(id, customer_id, venue_id, status)
VALUES
(501, 1, 101, 'COMPLETED'),
(502, 2, 102, 'COMPLETED'),
(503, 3, 101, 'COMPLETED');


-- ============================================
-- 7. INSERT SAMPLE FAVOURITES
-- ============================================

INSERT INTO favourites (customer_id, venue_id)
VALUES
(1, 101),
(1, 102),
(2, 101),
(2, 103),
(3, 102);


-- ============================================
-- 8. INSERT SAMPLE REVIEWS
-- ============================================

INSERT INTO reviews
(booking_id, customer_id, venue_id, rating,
 comment, moderation_status)
VALUES
(501, 1, 101, 5,
 'Excellent hall and facilities!', 'PUBLISHED'),

(502, 2, 102, 4,
 'Very good auditorium.', 'PUBLISHED'),

(503, 3, 101, 5,
 'Great experience.', 'PUBLISHED');


-- ============================================
-- 9. INDEXES
-- ============================================

CREATE INDEX idx_venues_status_city
ON venues(status, city);

CREATE INDEX idx_venues_category
ON venues(category);

CREATE INDEX idx_venues_base_price
ON venues(base_price);

CREATE INDEX idx_reviews_venue
ON reviews(venue_id);

CREATE INDEX idx_reviews_customer
ON reviews(customer_id);


-- ============================================
-- 10. SQL QUERY 1
-- Average rating per venue with at least 2 reviews
-- ============================================

SELECT
    v.id,
    v.name,
    AVG(r.rating) AS average_rating,
    COUNT(r.id) AS total_reviews
FROM venues v
JOIN reviews r
    ON v.id = r.venue_id
GROUP BY v.id, v.name
HAVING COUNT(r.id) >= 2;


-- ============================================
-- 11. SQL QUERY 2
-- Reviews with venue and customer names
-- ============================================

SELECT
    r.id AS review_id,
    v.name AS venue_name,
    u.name AS customer_name,
    r.rating,
    r.comment
FROM reviews r
JOIN venues v
    ON r.venue_id = v.id
JOIN users u
    ON r.customer_id = u.id;


-- ============================================
-- 12. SQL QUERY 3
-- Find favourites of a particular customer
-- ============================================

SELECT
    u.name AS customer_name,
    v.name AS venue_name,
    v.city,
    f.created_at
FROM favourites f
JOIN users u
    ON f.customer_id = u.id
JOIN venues v
    ON f.venue_id = v.id
WHERE f.customer_id = 1;


-- ============================================
-- 13. SQL QUERY 4
-- Venues that have never been reviewed
-- ============================================

SELECT
    v.id,
    v.name,
    v.city
FROM venues v
LEFT JOIN reviews r
    ON v.id = r.venue_id
WHERE r.id IS NULL;


-- ============================================
-- 14. SQL QUERY 5
-- Search venues using ILIKE and pagination
-- ============================================

SELECT
    id,
    name,
    city,
    category,
    capacity,
    base_price
FROM venues
WHERE status = 'APPROVED'
  AND is_active = TRUE
  AND city ILIKE '%kochi%'
  AND name ILIKE '%conference%'
ORDER BY base_price ASC, id ASC
LIMIT 10 OFFSET 0;

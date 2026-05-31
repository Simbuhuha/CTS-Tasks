-- =========================================================
-- ANSI SQL Using MySQL - Exercise Solutions
-- Theme: Local Community Event Portal
-- =========================================================


-- =========================================================
-- 1. User Upcoming Events
-- Show all upcoming events a user is registered for
-- in their city, sorted by event start date.
-- =========================================================
SELECT 
    u.full_name,
    u.city AS user_city,
    e.title AS event_name,
    e.start_date
FROM Users u
JOIN Registrations r 
    ON u.user_id = r.user_id
JOIN Events e 
    ON r.event_id = e.event_id
WHERE e.status = 'upcoming'
AND u.city = e.city
ORDER BY e.start_date;


-- =========================================================
-- 2. Top Rated Events
-- Events having highest average rating with at least
-- 10 feedback submissions.
-- =========================================================
SELECT 
    e.event_id,
    e.title,
    AVG(f.rating) AS avg_rating,
    COUNT(f.feedback_id) AS total_feedbacks
FROM Events e
JOIN Feedback f 
    ON e.event_id = f.event_id
GROUP BY e.event_id, e.title
HAVING COUNT(f.feedback_id) >= 10
ORDER BY avg_rating DESC;


-- =========================================================
-- 3. Inactive Users
-- Users who have not registered for any events
-- in the last 90 days.
-- =========================================================
SELECT 
    u.user_id,
    u.full_name,
    u.email
FROM Users u
LEFT JOIN Registrations r 
    ON u.user_id = r.user_id
    AND r.registration_date >= CURDATE() - INTERVAL 90 DAY
WHERE r.registration_id IS NULL;


-- =========================================================
-- 4. Peak Session Hours
-- Count sessions scheduled between 10 AM and 12 PM
-- for each event.
-- =========================================================
SELECT 
    e.title,
    COUNT(s.session_id) AS peak_hour_sessions
FROM Events e
JOIN Sessions s 
    ON e.event_id = s.event_id
WHERE TIME(s.start_time) BETWEEN '10:00:00' AND '12:00:00'
GROUP BY e.title;


-- =========================================================
-- 5. Most Active Cities
-- Top 5 cities with highest distinct registrations.
-- =========================================================
SELECT 
    e.city,
    COUNT(DISTINCT r.user_id) AS total_registrations
FROM Events e
JOIN Registrations r 
    ON e.event_id = r.event_id
GROUP BY e.city
ORDER BY total_registrations DESC
LIMIT 5;


-- =========================================================
-- 6. Event Resource Summary
-- Number of PDFs, images, and links uploaded
-- for each event.
-- =========================================================
SELECT 
    e.title,
    SUM(CASE WHEN resource_type = 'pdf' THEN 1 ELSE 0 END) AS pdf_count,
    SUM(CASE WHEN resource_type = 'image' THEN 1 ELSE 0 END) AS image_count,
    SUM(CASE WHEN resource_type = 'link' THEN 1 ELSE 0 END) AS link_count
FROM Events e
LEFT JOIN Resources r 
    ON e.event_id = r.event_id
GROUP BY e.title;


-- =========================================================
-- 7. Low Feedback Alerts
-- Users who gave rating less than 3.
-- =========================================================
SELECT 
    u.full_name,
    e.title AS event_name,
    f.rating,
    f.comments
FROM Feedback f
JOIN Users u 
    ON f.user_id = u.user_id
JOIN Events e 
    ON f.event_id = e.event_id
WHERE f.rating < 3;


-- =========================================================
-- 8. Sessions per Upcoming Event
-- Count sessions for all upcoming events.
-- =========================================================
SELECT 
    e.title,
    COUNT(s.session_id) AS total_sessions
FROM Events e
LEFT JOIN Sessions s 
    ON e.event_id = s.event_id
WHERE e.status = 'upcoming'
GROUP BY e.title;


-- =========================================================
-- 9. Organizer Event Summary
-- Number of events created by each organizer
-- grouped by status.
-- =========================================================
SELECT 
    u.full_name AS organizer_name,
    e.status,
    COUNT(e.event_id) AS total_events
FROM Users u
JOIN Events e 
    ON u.user_id = e.organizer_id
GROUP BY u.full_name, e.status
ORDER BY u.full_name;


-- =========================================================
-- 10. Feedback Gap
-- Events with registrations but no feedback.
-- =========================================================
SELECT 
    e.title
FROM Events e
JOIN Registrations r 
    ON e.event_id = r.event_id
LEFT JOIN Feedback f 
    ON e.event_id = f.event_id
WHERE f.feedback_id IS NULL
GROUP BY e.title;


-- =========================================================
-- 11. Daily New User Count
-- Users registered in the last 7 days.
-- =========================================================
SELECT 
    registration_date,
    COUNT(user_id) AS new_users
FROM Users
WHERE registration_date >= CURDATE() - INTERVAL 7 DAY
GROUP BY registration_date
ORDER BY registration_date;


-- =========================================================
-- 12. Event with Maximum Sessions
-- Event(s) having highest session count.
-- =========================================================
SELECT 
    e.title,
    COUNT(s.session_id) AS total_sessions
FROM Events e
JOIN Sessions s 
    ON e.event_id = s.event_id
GROUP BY e.event_id, e.title
HAVING COUNT(s.session_id) = (
    SELECT MAX(session_count)
    FROM (
        SELECT COUNT(*) AS session_count
        FROM Sessions
        GROUP BY event_id
    ) temp
);


-- =========================================================
-- 13. Average Rating per City
-- Average feedback rating of events in each city.
-- =========================================================
SELECT 
    e.city,
    ROUND(AVG(f.rating), 2) AS avg_rating
FROM Events e
JOIN Feedback f 
    ON e.event_id = f.event_id
GROUP BY e.city;


-- =========================================================
-- 14. Most Registered Events
-- Top 3 events based on registrations.
-- =========================================================
SELECT 
    e.title,
    COUNT(r.registration_id) AS total_registrations
FROM Events e
JOIN Registrations r 
    ON e.event_id = r.event_id
GROUP BY e.title
ORDER BY total_registrations DESC
LIMIT 3;


-- =========================================================
-- 15. Event Session Time Conflict
-- Detect overlapping sessions within same event.
-- =========================================================
SELECT 
    s1.event_id,
    s1.title AS session_1,
    s2.title AS session_2
FROM Sessions s1
JOIN Sessions s2
    ON s1.event_id = s2.event_id
    AND s1.session_id < s2.session_id
    AND s1.start_time < s2.end_time
    AND s1.end_time > s2.start_time;


-- =========================================================
-- 16. Unregistered Active Users
-- Users created account in last 30 days but
-- never registered for events.
-- =========================================================
SELECT 
    u.user_id,
    u.full_name
FROM Users u
LEFT JOIN Registrations r 
    ON u.user_id = r.user_id
WHERE u.registration_date >= CURDATE() - INTERVAL 30 DAY
AND r.registration_id IS NULL;


-- =========================================================
-- 17. Multi-Session Speakers
-- Speakers handling more than one session.
-- =========================================================
SELECT 
    speaker_name,
    COUNT(session_id) AS total_sessions
FROM Sessions
GROUP BY speaker_name
HAVING COUNT(session_id) > 1;


-- =========================================================
-- 18. Resource Availability Check
-- Events without any uploaded resources.
-- =========================================================
SELECT 
    e.title
FROM Events e
LEFT JOIN Resources r 
    ON e.event_id = r.event_id
WHERE r.resource_id IS NULL;


-- =========================================================
-- 19. Completed Events with Feedback Summary
-- Total registrations and average feedback rating.
-- =========================================================
SELECT 
    e.title,
    COUNT(DISTINCT r.registration_id) AS total_registrations,
    ROUND(AVG(f.rating), 2) AS avg_feedback_rating
FROM Events e
LEFT JOIN Registrations r 
    ON e.event_id = r.event_id
LEFT JOIN Feedback f 
    ON e.event_id = f.event_id
WHERE e.status = 'completed'
GROUP BY e.title;


-- =========================================================
-- 20. User Engagement Index
-- Events attended and feedback count per user.
-- =========================================================
SELECT 
    u.full_name,
    COUNT(DISTINCT r.event_id) AS events_attended,
    COUNT(DISTINCT f.feedback_id) AS feedbacks_submitted
FROM Users u
LEFT JOIN Registrations r 
    ON u.user_id = r.user_id
LEFT JOIN Feedback f 
    ON u.user_id = f.user_id
GROUP BY u.full_name;


-- =========================================================
-- 21. Top Feedback Providers
-- Top 5 users with most feedback entries.
-- =========================================================
SELECT 
    u.full_name,
    COUNT(f.feedback_id) AS total_feedbacks
FROM Users u
JOIN Feedback f 
    ON u.user_id = f.user_id
GROUP BY u.full_name
ORDER BY total_feedbacks DESC
LIMIT 5;


-- =========================================================
-- 22. Duplicate Registrations Check
-- Users registered multiple times for same event.
-- =========================================================
SELECT 
    user_id,
    event_id,
    COUNT(*) AS duplicate_count
FROM Registrations
GROUP BY user_id, event_id
HAVING COUNT(*) > 1;


-- =========================================================
-- 23. Registration Trends
-- Month-wise registration count for last 12 months.
-- =========================================================
SELECT 
    DATE_FORMAT(registration_date, '%Y-%m') AS month,
    COUNT(*) AS registration_count
FROM Registrations
WHERE registration_date >= CURDATE() - INTERVAL 12 MONTH
GROUP BY month
ORDER BY month;


-- =========================================================
-- 24. Average Session Duration per Event
-- Average duration in minutes.
-- =========================================================
SELECT 
    e.title,
    ROUND(AVG(TIMESTAMPDIFF(MINUTE, s.start_time, s.end_time)), 2)
        AS avg_session_duration
FROM Events e
JOIN Sessions s 
    ON e.event_id = s.event_id
GROUP BY e.title;


-- =========================================================
-- 25. Events Without Sessions
-- Events having no sessions scheduled.
-- =========================================================
SELECT 
    e.title
FROM Events e
LEFT JOIN Sessions s 
    ON e.event_id = s.event_id
WHERE s.session_id IS NULL;
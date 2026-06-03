SELECT u.full_name, e.title, e.start_date
FROM Users u
JOIN Registrations r ON u.user_id = r.user_id
JOIN Events e ON r.event_id = e.event_id
WHERE e.status = 'upcoming'
ORDER BY e.start_date;
SELECT e.event_id, e.title, AVG(f.rating) AS avg_rating
FROM Events e
JOIN Feedback f ON e.event_id = f.event_id
GROUP BY e.event_id, e.title
HAVING COUNT(f.feedback_id) >= 10
ORDER BY avg_rating DESC;

SELECT u.*
FROM Users u
LEFT JOIN Registrations r 
ON u.user_id = r.user_id 
AND r.registration_date >= DATE_SUB(CURDATE(), INTERVAL 90 DAY)
WHERE r.registration_id IS NULL;

SELECT event_id, COUNT(*) AS sessions_count
FROM Sessions
WHERE TIME(start_time) BETWEEN '10:00:00' AND '12:00:00'
GROUP BY event_id;

SELECT city, COUNT(DISTINCT user_id) AS total_users
FROM Users
GROUP BY city
ORDER BY total_users DESC
LIMIT 5;


SELECT e.event_id, e.title, COUNT(r.resource_id) AS total_resources
FROM Events e
LEFT JOIN Resources r ON e.event_id = r.event_id
GROUP BY e.event_id, e.title;

SELECT u.full_name, e.title, f.rating, f.comments
FROM Feedback f
JOIN Users u ON f.user_id = u.user_id
JOIN Events e ON f.event_id = e.event_id
WHERE f.rating < 3;

SELECT e.title, COUNT(s.session_id) AS total_sessions
FROM Events e
LEFT JOIN Sessions s ON e.event_id = s.event_id
WHERE e.status = 'upcoming'
GROUP BY e.title;

SELECT u.full_name, e.status, COUNT(e.event_id) AS total_events
FROM Users u
JOIN Events e ON u.user_id = e.organizer_id
GROUP BY u.full_name, e.status;

SELECT e.event_id, e.title
FROM Events e
JOIN Registrations r ON e.event_id = r.event_id
LEFT JOIN Feedback f ON e.event_id = f.event_id
WHERE f.feedback_id IS NULL;

SELECT registration_date, COUNT(*) AS new_users
FROM Users
GROUP BY registration_date;

SELECT event_id, COUNT(*) AS session_count
FROM Sessions
GROUP BY event_id
ORDER BY session_count DESC
LIMIT 1;

SELECT e.city, AVG(f.rating) AS avg_rating
FROM Events e
JOIN Feedback f ON e.event_id = f.event_id
GROUP BY e.city;
SELECT e.title, COUNT(r.registration_id) AS total_registrations
FROM Events e
JOIN Registrations r ON e.event_id = r.event_id
GROUP BY e.title
ORDER BY total_registrations DESC
LIMIT 3;

SELECT s1.event_id, s1.title, s2.title
FROM Sessions s1
JOIN Sessions s2 
ON s1.event_id = s2.event_id 
AND s1.session_id <> s2.session_id
WHERE s1.start_time < s2.end_time 
AND s1.end_time > s2.start_time;

SELECT u.*
FROM Users u
LEFT JOIN Registrations r ON u.user_id = r.user_id
WHERE u.registration_date >= DATE_SUB(CURDATE(), INTERVAL 30 DAY)
AND r.registration_id IS NULL;

SELECT speaker_name, COUNT(*) AS session_count
FROM Sessions
GROUP BY speaker_name
HAVING COUNT(*) > 1;

SELECT e.*
FROM Events e
LEFT JOIN Resources r ON e.event_id = r.event_id
WHERE r.resource_id IS NULL;

SELECT e.event_id, COUNT(r.registration_id) AS registrations,
AVG(f.rating) AS avg_rating
FROM Events e
LEFT JOIN Registrations r ON e.event_id = r.event_id
LEFT JOIN Feedback f ON e.event_id = f.event_id
WHERE e.status = 'completed'
GROUP BY e.event_id;

SELECT u.user_id,
COUNT(DISTINCT r.event_id) AS events_attended,
COUNT(DISTINCT f.feedback_id) AS feedback_count
FROM Users u
LEFT JOIN Registrations r ON u.user_id = r.user_id
LEFT JOIN Feedback f ON u.user_id = f.user_id
GROUP BY u.user_id;

SELECT u.full_name, COUNT(f.feedback_id) AS total_feedback
FROM Users u
JOIN Feedback f ON u.user_id = f.user_id
GROUP BY u.full_name
ORDER BY total_feedback DESC
LIMIT 5;

SELECT user_id, event_id, COUNT(*) AS count
FROM Registrations
GROUP BY user_id, event_id
HAVING COUNT(*) > 1;

SELECT DATE_FORMAT(registration_date, '%Y-%m') AS month,
COUNT(*) AS total
FROM Registrations
GROUP BY month
ORDER BY month;

SELECT event_id,
AVG(TIMESTAMPDIFF(MINUTE, start_time, end_time)) AS avg_duration
FROM Sessions
GROUP BY event_id;

SELECT e.*
FROM Events e
LEFT JOIN Sessions s ON e.event_id = s.event_id
WHERE s.session_id IS NULL;
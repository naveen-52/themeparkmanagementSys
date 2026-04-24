-- Seed a default ride so Join Queue and Board Ride work on fresh startup
INSERT INTO rides (name, description, capacity, duration_minutes, min_height_cm, status, created_at, updated_at)
SELECT 'Thunderbolt', 'The fastest roller coaster in the park!', 30, 4, 120, 'OPERATIONAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM rides WHERE name = 'Thunderbolt');

INSERT INTO rides (name, description, capacity, duration_minutes, min_height_cm, status, created_at, updated_at)
SELECT 'Splash Mountain', 'A thrilling water log flume ride.', 25, 6, 100, 'OPERATIONAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM rides WHERE name = 'Splash Mountain');

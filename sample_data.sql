-- Sample Data for Reminder App
-- Note: Passwords are BCrypt encoded for 'password123'

INSERT INTO users (name, email, password, phone_number) VALUES 
('Admin User', 'admin@example.com', '$2a$10$8.UnVuG9HHgffUDAlk8qnO6CkSdzLTMzVv27Ei93r.07.7z8S4H2u', '1234567890'),
('Test User', 'test@example.com', '$2a$10$8.UnVuG9HHgffUDAlk8qnO6CkSdzLTMzVv27Ei93r.07.7z8S4H2u', '0987654321');

-- The IDs are assumed to be 1 and 2
INSERT INTO reminders (title, description, date_time, priority, completed, notified, frequency, user_id) VALUES 
('Project Deadline', 'Submit the final report', '2026-12-31 23:59:59', 'HIGH', false, false, 'ONCE', 1),
('Morning Sync', 'Daily team meeting', '2026-05-03 09:00:00', 'MEDIUM', false, false, 'DAILY', 1),
('Pay Bills', 'Electric and Water bills', '2026-05-10 10:00:00', 'LOW', false, false, 'WEEKLY', 2);

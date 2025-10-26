-- Insert users (ignore if username exists)
INSERT IGNORE INTO users (username, password, email) VALUES
('admin', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'admin@example.com'),
('user', '$2a$10$PMyyY3i7K0o8z4x2v3q3Wes8f6m2p8n0m2n0m2n0m2n0m2n0m2n0m', 'user@example.com'),
('agent', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'agent@example.com');

-- Insert roles (ignore duplicates)
INSERT IGNORE INTO users_roles (users_id, roles) VALUES
((SELECT id FROM users WHERE username = 'admin'), 'ADMIN'),
((SELECT id FROM users WHERE username = 'user'), 'USER'),
((SELECT id FROM users WHERE username = 'agent'), 'SUPPORT_AGENT');
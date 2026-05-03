-- Seed default admin account (runs on every startup, INSERT IGNORE skips if already exists)
-- Login: username=admin, password=admin123
INSERT IGNORE INTO users (username, password, email, address, role)
VALUES ('admin', 'admin123', 'admin@shopzone.com', 'Admin HQ', 'ADMIN');

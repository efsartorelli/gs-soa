-- Initial schema for Monitoring Energy
CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS readings (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  value DOUBLE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- roles stored as element collection: JPA will use a join table; Flyway skip creating it to allow JPA to manage or add custom table if needed

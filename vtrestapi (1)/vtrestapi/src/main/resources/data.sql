MERGE INTO users (username, password, role)
    KEY(username)
    VALUES ('admin', '$2a$10$slYQmyNdgTY18LGvgxUtHOSe0Gj9/oKxQMT5kksOEXKoPCQTVwkUm', 'ROLE_ADMIN');
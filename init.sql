-- Удаляем таблицы, если они есть (для чистого перезапуска)
DROP TABLE IF EXISTS history;
DROP TABLE IF EXISTS promo_codes;
DROP TABLE IF EXISTS users;

-- Таблица пользователей
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    login VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    score INTEGER DEFAULT 0
);

-- Таблица промокодов
CREATE TABLE promo_codes (
    id SERIAL PRIMARY KEY,
    code VARCHAR(20) UNIQUE NOT NULL,
    points INTEGER NOT NULL,
    is_active BOOLEAN DEFAULT TRUE
);

-- Таблица истории начислений
CREATE TABLE history (
    id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(id),
    description VARCHAR(255) NOT NULL,
    points INTEGER NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Наполняем данными
INSERT INTO users (login, password_hash, score) VALUES 
('ivan_ivanov', 'password123', 1250),
('petr_petrov', 'pass456', 2100),
('alex_smith', 'admin', 1950),
('maria_k', 'qwerty', 1800),
('dmitry_v', '12345', 1700),
('elena_m', 'elena', 1600),
('sergey_p', 'serg', 1500),
('anna_s', 'anna', 1400),
('maxim_g', 'max', 1300),
('olga_n', 'olga', 1200);

INSERT INTO promo_codes (code, points) VALUES 
('SFEDU_2024', 100),
('WINTER_FEST', 250),
('SPRING_UP', 150),
('LECTURE_10', 50),
('HACK_PRO', 500);

INSERT INTO history (user_id, description, points, created_at) VALUES 
(1, 'Активация промокода WINTER_FEST', 250, '2024-01-12 10:00:00'),
(1, 'Посещение лекции', 50, '2024-01-10 14:00:00'),
(2, 'Победа в Хакатоне', 500, '2024-01-08 18:30:00');

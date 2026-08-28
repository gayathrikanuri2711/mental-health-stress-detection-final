-- Mental Health Stress Detection Database Schema
-- Database: mental_health_db

CREATE DATABASE IF NOT EXISTS mental_health_db;
USE mental_health_db;

-- 1. Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    avatar_url VARCHAR(255),
    streak_count INT DEFAULT 0,
    last_check_in_date DATE,
    has_completed_baseline BOOLEAN DEFAULT FALSE,
    baseline_stress_score DOUBLE DEFAULT 0.0,
    baseline_category VARCHAR(50) DEFAULT 'UNASSESSED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 2. User Roles Table
CREATE TABLE IF NOT EXISTS user_roles (
    user_id BIGINT NOT NULL,
    role VARCHAR(50) NOT NULL,
    PRIMARY KEY (user_id, role),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 3. Baseline Assessments Table (Mode 2)
CREATE TABLE IF NOT EXISTS baseline_assessments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    total_score DOUBLE NOT NULL,
    stress_category VARCHAR(50) NOT NULL,
    resilience_score DOUBLE NOT NULL,
    pss_score INT NOT NULL,
    gad_score INT NOT NULL,
    sleep_hours DOUBLE NOT NULL,
    exercise_frequency VARCHAR(50) NOT NULL,
    work_hours DOUBLE NOT NULL,
    primary_triggers VARCHAR(255),
    vulnerability_notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 4. Chat Sessions & Messages (Mode 1)
CREATE TABLE IF NOT EXISTS chat_sessions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    session_title VARCHAR(150) DEFAULT 'Daily Companion Check-in',
    started_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ended_at TIMESTAMP NULL,
    average_stress_score DOUBLE DEFAULT 0.0,
    dominant_emotion VARCHAR(50) DEFAULT 'NEUTRAL',
    status VARCHAR(30) DEFAULT 'ACTIVE',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS chat_messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    session_id BIGINT NOT NULL,
    sender VARCHAR(20) NOT NULL, -- 'USER' or 'AI'
    message_text TEXT NOT NULL,
    stress_score DOUBLE DEFAULT 0.0,
    stress_category VARCHAR(50) DEFAULT 'LOW',
    sentiment VARCHAR(30) DEFAULT 'NEUTRAL',
    sentiment_score DOUBLE DEFAULT 0.0,
    detected_triggers VARCHAR(255),
    cognitive_distortion VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (session_id) REFERENCES chat_sessions(id) ON DELETE CASCADE
);

-- 5. Stress Logs (Real-time tracking for Dashboard Analytics)
CREATE TABLE IF NOT EXISTS stress_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    stress_score DOUBLE NOT NULL,
    stress_category VARCHAR(50) NOT NULL,
    sentiment VARCHAR(30) NOT NULL,
    trigger_category VARCHAR(100),
    source VARCHAR(50) NOT NULL, -- 'CHAT', 'QUESTIONNAIRE', 'MANUAL_CHECKIN'
    notes VARCHAR(255),
    logged_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 6. Coping Strategies Catalog (Mode 3)
CREATE TABLE IF NOT EXISTS coping_strategies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    category VARCHAR(50) NOT NULL, -- 'BREATHING', 'GROUNDING', 'COGNITIVE', 'PHYSICAL', 'MINDFULNESS', 'CRISIS'
    target_stress_level VARCHAR(50) NOT NULL, -- 'LOW', 'MODERATE', 'HIGH', 'SEVERE', 'ALL'
    duration_minutes INT NOT NULL,
    description TEXT NOT NULL,
    instructions TEXT NOT NULL,
    icon_name VARCHAR(50) DEFAULT 'Activity',
    color_scheme VARCHAR(50) DEFAULT 'blue',
    is_interactive BOOLEAN DEFAULT FALSE,
    interactive_tool_type VARCHAR(50) -- 'BREATHING_478', 'GROUNDING_54321', 'SOUNDSCAPE', 'EMERGENCY_SOS'
);

-- 7. Coping Logs (Effectiveness tracking)
CREATE TABLE IF NOT EXISTS coping_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    strategy_id BIGINT NOT NULL,
    pre_stress_rating INT NOT NULL,  -- 1 to 10
    post_stress_rating INT NOT NULL, -- 1 to 10
    duration_seconds INT DEFAULT 0,
    notes TEXT,
    completed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (strategy_id) REFERENCES coping_strategies(id) ON DELETE CASCADE
);

-- 8. Notification Settings & Reminders
CREATE TABLE IF NOT EXISTS notification_settings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    enable_daily_reminders BOOLEAN DEFAULT TRUE,
    reminder_time VARCHAR(10) DEFAULT '09:00',
    enable_push_notifications BOOLEAN DEFAULT TRUE,
    enable_streak_alerts BOOLEAN DEFAULT TRUE,
    enable_affirmations BOOLEAN DEFAULT TRUE,
    fcm_token VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 9. In-App Notifications Queue
CREATE TABLE IF NOT EXISTS in_app_notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(150) NOT NULL,
    message TEXT NOT NULL,
    type VARCHAR(50) DEFAULT 'CHECK_IN', -- 'CHECK_IN', 'STREAK', 'AFFIRMATION', 'HIGH_STRESS_ALERT'
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

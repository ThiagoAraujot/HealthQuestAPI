-- ================================================================
--  FLYWAY MIGRATION SCRIPT - V1__INIT.sql
--  Projeto: Health Quests - Sistema de Missões de Saúde
--  Banco: PostgreSQL
-- ================================================================


-- ================================================================
-- TABELA: missions
-- ================================================================
CREATE TABLE missions (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    category VARCHAR(50) NOT NULL,
    target_value INTEGER NOT NULL,
    unit VARCHAR(50) NOT NULL,
    default_points INTEGER NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ENUM (CHECK) para MissionCategory
ALTER TABLE missions
    ADD CONSTRAINT chk_missions_category
    CHECK (category IN ('STEPS', 'SLEEP', 'HYDRATION', 'NUTRITION', 'EXERCISE'));


-- ================================================================
-- TABELA: user_missions
-- ================================================================
CREATE TABLE user_missions (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    mission_id BIGINT NOT NULL,
    date DATE NOT NULL,
    status VARCHAR(50) NOT NULL,
    earned_points INTEGER DEFAULT 0,
    completed_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_mission_mission FOREIGN KEY (mission_id)
        REFERENCES missions (id) ON DELETE CASCADE
);

-- ENUM (CHECK) para MissionStatus
ALTER TABLE user_missions
    ADD CONSTRAINT chk_user_missions_status
    CHECK (status IN ('PENDING', 'IN_PROGRESS', 'COMPLETED'));


-- ================================================================
-- TABELA: user_progress
-- ================================================================
CREATE TABLE user_progress (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    total_points INTEGER DEFAULT 0,
    level INTEGER DEFAULT 1,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- ================================================================
-- TABELA: daily_quest_generation_rule
-- ================================================================
CREATE TABLE daily_quest_generation_rule (
    id BIGSERIAL PRIMARY KEY,
    category VARCHAR(50) NOT NULL,
    default_target_value INTEGER NOT NULL,
    default_points INTEGER NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ENUM (CHECK) para MissionCategory dentro de regras
ALTER TABLE daily_quest_generation_rule
    ADD CONSTRAINT chk_daily_rules_category
    CHECK (category IN ('STEPS', 'SLEEP', 'HYDRATION', 'NUTRITION', 'EXERCISE'));

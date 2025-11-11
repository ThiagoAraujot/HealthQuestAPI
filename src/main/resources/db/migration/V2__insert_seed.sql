-- ================================================================
--  FLYWAY MIGRATION SCRIPT - V2__INSERT_SEED.sql
--  Projeto: Health Quests - Sistema de Missões de Saúde
--  Banco: PostgreSQL
--  Objetivo: Popular tabelas com dados iniciais
-- ================================================================


-- ================================================================
-- MISSIONS
-- ================================================================
INSERT INTO missions (title, description, category, target_value, unit, default_points)
VALUES
    ('Caminhar 10.000 passos', 'Complete 10k passos no dia.', 'STEPS', 10000, 'steps', 50),
    ('Dormir 8 horas', 'Mantenha uma noite de sono saudável.', 'SLEEP', 8, 'hours', 40),
    ('Beber 2 litros de água', 'Hidratação diária recomendada.', 'HYDRATION', 2000, 'ml', 30),
    ('Comer 3 porções de frutas', 'Inclua frutas na sua dieta diária.', 'NUTRITION', 3, 'servings', 25),
    ('Treinar 30 minutos', 'Realize exercícios físicos por pelo menos 30 minutos.', 'EXERCISE', 30, 'minutes', 60);


-- ================================================================
-- DAILY QUEST GENERATION RULES
-- ================================================================
INSERT INTO daily_quest_generation_rule (category, default_target_value, default_points, active)
VALUES
    ('STEPS', 8000, 40, TRUE),
    ('SLEEP', 7, 30, TRUE),
    ('HYDRATION', 1500, 20, TRUE),
    ('NUTRITION', 2, 15, TRUE),
    ('EXERCISE', 20, 45, TRUE);


-- ================================================================
-- USER PROGRESS
-- ================================================================
-- Pontuações iniciais para dois usuários fictícios
INSERT INTO user_progress (user_id, total_points, level)
VALUES
    (1, 120, 2),
    (2, 250, 3);


-- ================================================================
-- USER MISSIONS
-- ================================================================
-- Associa missões aos usuários fictícios
INSERT INTO user_missions (user_id, mission_id, date, status, earned_points, completed_at)
VALUES
    -- Usuário 1
    (1, 1, CURRENT_DATE, 'COMPLETED', 50, CURRENT_TIMESTAMP),
    (1, 3, CURRENT_DATE, 'IN_PROGRESS', 10, NULL),

    -- Usuário 2
    (2, 2, CURRENT_DATE, 'COMPLETED', 40, CURRENT_TIMESTAMP),
    (2, 5, CURRENT_DATE, 'PENDING', 0, NULL);

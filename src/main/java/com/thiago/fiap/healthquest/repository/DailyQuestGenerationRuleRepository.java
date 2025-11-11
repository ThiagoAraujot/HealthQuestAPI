package com.thiago.fiap.healthquest.repository;

import com.thiago.fiap.healthquest.domain.dailyQuestGenerationRule.DailyQuestGenerationRule;
import com.thiago.fiap.healthquest.domain.mission.MissionCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DailyQuestGenerationRuleRepository extends JpaRepository<DailyQuestGenerationRule, Long> {

    // Apenas regras ativas
    List<DailyQuestGenerationRule> findByActiveTrue();

    // Regras por categoria
    List<DailyQuestGenerationRule> findByCategory(MissionCategory category);

    // Regras ativas por categoria
    List<DailyQuestGenerationRule> findByCategoryAndActiveTrue(MissionCategory category);
}

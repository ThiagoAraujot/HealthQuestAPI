package com.thiago.fiap.healthquest.domain.dailyQuestGenerationRule;

import com.thiago.fiap.healthquest.domain.mission.MissionCategory;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "daily_quest_generation_rules")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DailyQuestGenerationRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private MissionCategory category;

    @NotNull
    @Min(0)
    @Column(name = "default_target_value", nullable = false)
    private Integer defaultTargetValue;

    @NotNull
    @Min(0)
    @Column(name = "default_points", nullable = false)
    private Integer defaultPoints;

    @NotNull
    @Column(nullable = false)
    private Boolean active;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @CreationTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

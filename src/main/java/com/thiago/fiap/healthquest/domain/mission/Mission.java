package com.thiago.fiap.healthquest.domain.mission;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;


@Entity
@Table(name = "missions")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Mission
{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MissionCategory category;

    @NotNull
    @Min(0)
    @Column(nullable = false)
    private Integer targetValue;

    @NotBlank
    @Column(nullable = false)
    private String unit;

    @NotNull
    @Min(0)
    @Column(name = "default_points", nullable = false)
    private Integer defaultPoints;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @CreationTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

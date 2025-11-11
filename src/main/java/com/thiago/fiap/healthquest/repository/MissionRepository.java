package com.thiago.fiap.healthquest.repository;

import com.thiago.fiap.healthquest.domain.mission.Mission;
import com.thiago.fiap.healthquest.domain.mission.MissionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MissionRepository extends JpaRepository<Mission, Long> {

    List<Mission> findByCategory(MissionCategory category);

    List<Mission> findByTitleContainingIgnoreCase(String title);
}
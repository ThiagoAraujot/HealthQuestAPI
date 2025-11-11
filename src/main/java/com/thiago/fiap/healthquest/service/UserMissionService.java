package com.thiago.fiap.healthquest.service;

import com.thiago.fiap.healthquest.domain.mission.Mission;
import com.thiago.fiap.healthquest.domain.userMission.UserMission;
import com.thiago.fiap.healthquest.dto.userMission.UserMissionRequestDto;
import com.thiago.fiap.healthquest.dto.userMission.UserMissionResponseDto;
import com.thiago.fiap.healthquest.mapper.UserMissionMapper;
import com.thiago.fiap.healthquest.repository.MissionRepository;
import com.thiago.fiap.healthquest.repository.UserMissionRepository;
import com.thiago.fiap.healthquest.infrastructure.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserMissionService {

    private final UserMissionRepository userMissionRepository;
    private final MissionRepository missionRepository;
    private final UserMissionMapper mapper;

    public UserMissionService(
            UserMissionRepository userMissionRepository,
            MissionRepository missionRepository,
            UserMissionMapper mapper
    ) {
        this.userMissionRepository = userMissionRepository;
        this.missionRepository = missionRepository;
        this.mapper = mapper;
    }

    public UserMissionResponseDto create(UserMissionRequestDto dto) {

        Mission mission = missionRepository.findById(dto.missionId())
                .orElseThrow(() -> new ResourceNotFoundException("Mission not found"));

        UserMission entity = mapper.toEntity(dto);
        entity.setMission(mission);

        UserMission saved = userMissionRepository.save(entity);

        return mapper.toResponse(saved, true);
    }

    public List<UserMissionResponseDto> findAll() {
        return userMissionRepository.findAll()
                .stream()
                .map(e -> mapper.toResponse(e, true))
                .collect(Collectors.toList());
    }

    public UserMissionResponseDto findById(Long id) {
        UserMission entity = userMissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("UserMission not found"));

        return mapper.toResponse(entity, true);
    }

    public UserMissionResponseDto update(Long id, UserMissionRequestDto dto) {

        UserMission entity = userMissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("UserMission not found"));

        Mission mission = missionRepository.findById(dto.missionId())
                .orElseThrow(() -> new ResourceNotFoundException("Mission not found"));

        entity.setUserId(dto.userId());
        entity.setDate(dto.date());
        entity.setMission(mission);

        UserMission updated = userMissionRepository.save(entity);

        return mapper.toResponse(updated, true);
    }

    public void delete(Long id) {
        if (!userMissionRepository.existsById(id)) {
            throw new ResourceNotFoundException("UserMission not found");
        }
        userMissionRepository.deleteById(id);
    }
}

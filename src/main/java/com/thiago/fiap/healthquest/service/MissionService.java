package com.thiago.fiap.healthquest.service;

import com.thiago.fiap.healthquest.domain.mission.Mission;
import com.thiago.fiap.healthquest.dto.mission.MissionRequestDto;
import com.thiago.fiap.healthquest.dto.mission.MissionResponseDto;
import com.thiago.fiap.healthquest.mapper.MissionMapper;
import com.thiago.fiap.healthquest.repository.MissionRepository;
import com.thiago.fiap.healthquest.infrastructure.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MissionService {

    private final MissionRepository missionRepository;
    private final MissionMapper missionMapper;

    public MissionService(MissionRepository missionRepository, MissionMapper missionMapper) {
        this.missionRepository = missionRepository;
        this.missionMapper = missionMapper;
    }

    public MissionResponseDto create(MissionRequestDto dto) {
        Mission mission = missionMapper.toEntity(dto);
        Mission saved = missionRepository.save(mission);
        return missionMapper.toResponse(saved);
    }

    public List<MissionResponseDto> findAll() {
        return missionRepository.findAll()
                .stream()
                .map(missionMapper::toResponse)
                .collect(Collectors.toList());
    }

    public MissionResponseDto findById(Long id) {
        Mission mission = missionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mission not found"));
        return missionMapper.toResponse(mission);
    }

    public MissionResponseDto update(Long id, MissionRequestDto dto) {
        Mission mission = missionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mission not found"));

        mission.setTitle(dto.title());
        mission.setDescription(dto.description());
        mission.setCategory(dto.category());
        mission.setTargetValue(dto.targetValue());
        mission.setUnit(dto.unit());
        mission.setDefaultPoints(dto.defaultPoints());

        Mission updated = missionRepository.save(mission);

        return missionMapper.toResponse(updated);
    }

    public void delete(Long id) {
        if (!missionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Mission not found");
        }
        missionRepository.deleteById(id);
    }
}

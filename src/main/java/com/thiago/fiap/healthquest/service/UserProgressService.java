package com.thiago.fiap.healthquest.service;

import com.thiago.fiap.healthquest.domain.userProgress.UserProgress;
import com.thiago.fiap.healthquest.dto.userProgress.UserProgressRequestDto;
import com.thiago.fiap.healthquest.dto.userProgress.UserProgressResponseDto;
import com.thiago.fiap.healthquest.mapper.UserProgressMapper;
import com.thiago.fiap.healthquest.repository.UserProgressRepository;
import com.thiago.fiap.healthquest.infrastructure.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserProgressService {

    private final UserProgressRepository repository;
    private final UserProgressMapper mapper;

    public UserProgressService(UserProgressRepository repository, UserProgressMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public UserProgressResponseDto create(UserProgressRequestDto dto) {
        UserProgress entity = mapper.toEntity(dto);
        UserProgress saved = repository.save(entity);
        return mapper.toResponse(saved);
    }

    public List<UserProgressResponseDto> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public UserProgressResponseDto findById(Long id) {
        UserProgress entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("UserProgress not found"));

        return mapper.toResponse(entity);
    }

    public UserProgressResponseDto update(Long id, UserProgressRequestDto dto) {
        UserProgress entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("UserProgress not found"));

        if (dto.totalPoints() != null)
            entity.setTotalPoints(dto.totalPoints());

        if (dto.level() != null)
            entity.setLevel(dto.level());

        UserProgress updated = repository.save(entity);

        return mapper.toResponse(updated);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("UserProgress not found");
        }
        repository.deleteById(id);
    }
}

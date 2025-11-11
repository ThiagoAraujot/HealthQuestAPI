package com.thiago.fiap.healthquest.service;

import com.thiago.fiap.healthquest.domain.dailyQuestGenerationRule.DailyQuestGenerationRule;
import com.thiago.fiap.healthquest.dto.dailyQuestRule.DailyQuestRuleRequestDto;
import com.thiago.fiap.healthquest.dto.dailyQuestRule.DailyQuestRuleResponseDto;
import com.thiago.fiap.healthquest.mapper.DailyQuestRuleMapper;
import com.thiago.fiap.healthquest.repository.DailyQuestGenerationRuleRepository;
import com.thiago.fiap.healthquest.infrastructure.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DailyQuestRuleService {

    private final DailyQuestGenerationRuleRepository repository;
    private final DailyQuestRuleMapper mapper;

    public DailyQuestRuleService(DailyQuestGenerationRuleRepository repository, DailyQuestRuleMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public DailyQuestRuleResponseDto create(DailyQuestRuleRequestDto dto) {
        DailyQuestGenerationRule entity = mapper.toEntity(dto);
        DailyQuestGenerationRule saved = repository.save(entity);
        return mapper.toResponse(saved);
    }

    public List<DailyQuestRuleResponseDto> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public DailyQuestRuleResponseDto findById(Long id) {
        DailyQuestGenerationRule entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rule not found"));

        return mapper.toResponse(entity);
    }

    public DailyQuestRuleResponseDto update(Long id, DailyQuestRuleRequestDto dto) {
        DailyQuestGenerationRule entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rule not found"));

        entity.setCategory(dto.category());
        entity.setDefaultTargetValue(dto.defaultTargetValue());
        entity.setDefaultPoints(dto.defaultPoints());
        entity.setActive(dto.active());

        DailyQuestGenerationRule updated = repository.save(entity);

        return mapper.toResponse(updated);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Rule not found");
        }
        repository.deleteById(id);
    }
}

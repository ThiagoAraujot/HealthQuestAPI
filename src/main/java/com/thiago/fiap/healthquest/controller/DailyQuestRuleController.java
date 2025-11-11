package com.thiago.fiap.healthquest.controller;

import com.thiago.fiap.healthquest.dto.dailyQuestRule.DailyQuestRuleRequestDto;
import com.thiago.fiap.healthquest.dto.dailyQuestRule.DailyQuestRuleResponseDto;
import com.thiago.fiap.healthquest.service.DailyQuestRuleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/v1/daily-rules")
public class DailyQuestRuleController {

    private final DailyQuestRuleService service;

    public DailyQuestRuleController(DailyQuestRuleService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DailyQuestRuleResponseDto> create(@RequestBody DailyQuestRuleRequestDto dto) {
        DailyQuestRuleResponseDto created = service.create(dto);
        return ResponseEntity
                .created(URI.create("api/v1/daily-rules/" + created.id()))
                .body(created);
    }

    @GetMapping
    public ResponseEntity<List<DailyQuestRuleResponseDto>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DailyQuestRuleResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody DailyQuestRuleRequestDto dto) {
        service.update(id, dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}


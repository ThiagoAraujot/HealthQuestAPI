package com.thiago.fiap.healthquest.controller;

import com.thiago.fiap.healthquest.dto.mission.MissionRequestDto;
import com.thiago.fiap.healthquest.dto.mission.MissionResponseDto;
import com.thiago.fiap.healthquest.service.MissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.net.URI;

@RestController
@RequestMapping("/api/v1/missions")
public class MissionController {


    private final MissionService missionService;

    public MissionController(MissionService missionService) {
        this.missionService = missionService;
    }

    @PostMapping
    public ResponseEntity<MissionResponseDto> create(@RequestBody MissionRequestDto dto) {
        MissionResponseDto created = missionService.create(dto);
        return ResponseEntity
                .created(URI.create("/api/v1/missions/" + created.id()))
                .body(created);
    }

    @GetMapping
    public ResponseEntity<List<MissionResponseDto>> findAll() {
        return ResponseEntity.ok(missionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MissionResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(missionService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody MissionRequestDto dto) {
        missionService.update(id, dto);
        return ResponseEntity.noContent().build(); // 204
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        missionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
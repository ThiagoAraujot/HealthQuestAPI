package com.thiago.fiap.healthquest.controller;

import com.thiago.fiap.healthquest.dto.userMission.UserMissionRequestDto;
import com.thiago.fiap.healthquest.dto.userMission.UserMissionResponseDto;
import com.thiago.fiap.healthquest.service.UserMissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/v1/user-missions")
public class UserMissionController {

    private final UserMissionService userMissionService;

    public UserMissionController(UserMissionService userMissionService) {
        this.userMissionService = userMissionService;
    }

    @PostMapping
    public ResponseEntity<UserMissionResponseDto> create(@RequestBody UserMissionRequestDto dto) {
        UserMissionResponseDto created = userMissionService.create(dto);
        return ResponseEntity
                .created(URI.create("/api/v1/user-missions/" + created.id()))
                .body(created);
    }

    @GetMapping
    public ResponseEntity<List<UserMissionResponseDto>> findAll() {
        return ResponseEntity.ok(userMissionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserMissionResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(userMissionService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody UserMissionRequestDto dto) {
        userMissionService.update(id, dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userMissionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

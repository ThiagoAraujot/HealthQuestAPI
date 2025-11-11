package com.thiago.fiap.healthquest.controller;

import com.thiago.fiap.healthquest.dto.userProgress.UserProgressRequestDto;
import com.thiago.fiap.healthquest.dto.userProgress.UserProgressResponseDto;
import com.thiago.fiap.healthquest.service.UserProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/v1/user-progress")
public class UserProgressController {

    private final UserProgressService userProgressService;

    public UserProgressController(UserProgressService userProgressService) {
        this.userProgressService = userProgressService;
    }

    @PostMapping
    public ResponseEntity<UserProgressResponseDto> create(@RequestBody UserProgressRequestDto dto) {
        UserProgressResponseDto created = userProgressService.create(dto);
        return ResponseEntity
                .created(URI.create("api/v1/user-progress/" + created.id()))
                .body(created);
    }

    @GetMapping
    public ResponseEntity<List<UserProgressResponseDto>> findAll() {
        return ResponseEntity.ok(userProgressService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserProgressResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(userProgressService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody UserProgressRequestDto dto) {
        userProgressService.update(id, dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userProgressService.delete(id);
        return ResponseEntity.noContent().build();
    }
}


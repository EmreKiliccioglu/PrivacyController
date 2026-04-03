package com.emre.privacycontrol.controller;

import com.emre.privacycontrol.dto.request.PlatformRequestDto;
import com.emre.privacycontrol.dto.response.PlatformResponseDto;
import com.emre.privacycontrol.service.PlatformService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/platforms")
public class PlatformController {

    private final PlatformService platformService;

    public PlatformController(PlatformService platformService) {
        this.platformService = platformService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<PlatformResponseDto> createPlatform(
            @RequestBody PlatformRequestDto request) {
        return ResponseEntity.ok(platformService.createPlatform(request));
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<PlatformResponseDto> getPlatformById(
            @PathVariable Long id) {
        return ResponseEntity.ok(platformService.getPlatformById(id));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<PlatformResponseDto>> getAllPlatforms() {
        return ResponseEntity.ok(platformService.getAllPlatforms());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<PlatformResponseDto> updatePlatform(
            @PathVariable Long id,
            @RequestBody PlatformRequestDto request) {
        return ResponseEntity.ok(platformService.updatePlatform(id, request));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlatform(@PathVariable Long id) {
        platformService.deletePlatform(id);
        return ResponseEntity.noContent().build();
    }
}

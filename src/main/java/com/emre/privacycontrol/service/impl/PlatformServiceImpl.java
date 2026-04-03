package com.emre.privacycontrol.service.impl;

import com.emre.privacycontrol.dto.request.PlatformRequestDto;
import com.emre.privacycontrol.dto.response.PlatformResponseDto;
import com.emre.privacycontrol.entity.PlatformEntity;
import com.emre.privacycontrol.mapper.PlatformMapper;
import com.emre.privacycontrol.repository.PlatformRepository;
import com.emre.privacycontrol.service.PlatformService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlatformServiceImpl implements PlatformService {

    private final PlatformRepository platformRepository;
    private final PlatformMapper platformMapper;

    public PlatformServiceImpl(PlatformRepository platformRepository,
                               PlatformMapper platformMapper) {
        this.platformRepository = platformRepository;
        this.platformMapper = platformMapper;
    }

    @Override
    public PlatformResponseDto createPlatform(PlatformRequestDto request) {

        if (platformRepository.existsByName(request.getName())) {
            throw new RuntimeException("Platform with this name already exists");
        }

        PlatformEntity entity = platformMapper.toEntity(request);
        PlatformEntity saved = platformRepository.save(entity);

        return platformMapper.toDto(saved);
    }

    @Override
    public PlatformResponseDto getPlatformById(Long id) {
        PlatformEntity entity = platformRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Platform not found"));
        return platformMapper.toDto(entity);
    }

    @Override
    public List<PlatformResponseDto> getAllPlatforms() {
        return platformRepository.findAll()
                .stream()
                .map(platformMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PlatformResponseDto updatePlatform(Long id, PlatformRequestDto request) {

        PlatformEntity entity = platformRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Platform not found"));

        entity.setName(request.getName());
        entity.setWebsiteUrl(request.getWebsiteUrl());
        entity.setCategory(request.getCategory());

        PlatformEntity updated = platformRepository.save(entity);
        return platformMapper.toDto(updated);
    }

    @Override
    public void deletePlatform(Long id) {

        PlatformEntity entity = platformRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Platform not found"));

        platformRepository.delete(entity);
    }
}
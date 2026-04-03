package com.emre.privacycontrol.service;

import com.emre.privacycontrol.dto.request.PlatformRequestDto;
import com.emre.privacycontrol.dto.response.PlatformResponseDto;

import java.util.List;

public interface PlatformService {

    PlatformResponseDto createPlatform(PlatformRequestDto request);

    PlatformResponseDto getPlatformById(Long id);

    List<PlatformResponseDto> getAllPlatforms();

    PlatformResponseDto updatePlatform(Long id, PlatformRequestDto request);

    void deletePlatform(Long id);
}

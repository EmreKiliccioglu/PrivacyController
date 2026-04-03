package com.emre.privacycontrol.mapper;

import com.emre.privacycontrol.dto.request.PlatformRequestDto;
import com.emre.privacycontrol.dto.response.PlatformResponseDto;
import com.emre.privacycontrol.entity.PlatformEntity;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class PlatformMapper {

    // DTO -> Entity
    public PlatformEntity toEntity(PlatformRequestDto dto) {
        PlatformEntity entity = new PlatformEntity();
        entity.setName(dto.getName());
        entity.setWebsiteUrl(dto.getWebsiteUrl());
        entity.setCategory(dto.getCategory());
        return entity;
    }

    // Entity -> DTO
    public PlatformResponseDto toDto(PlatformEntity entity) {
        PlatformResponseDto dto = new PlatformResponseDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setWebsiteUrl(entity.getWebsiteUrl());
        dto.setCategory(entity.getCategory());

        if (entity.getAccounts() != null) {
            dto.setAccountIds(
                    entity.getAccounts()
                            .stream()
                            .map(a -> a.getId())
                            .collect(Collectors.toList())
            );
        }
        return dto;
    }
}
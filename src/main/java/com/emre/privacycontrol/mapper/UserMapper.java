package com.emre.privacycontrol.mapper;

import com.emre.privacycontrol.dto.request.UserRequestDto;
import com.emre.privacycontrol.dto.response.UserResponseDto;
import com.emre.privacycontrol.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {

    // DTO -> Entity
    public UserEntity toEntity(UserRequestDto dto) {
        UserEntity entity = new UserEntity();
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        return entity;
    }

    // Entity -> DTO
    public UserResponseDto toDto(UserEntity entity) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(entity.getId());
        dto.setEmail(entity.getEmail());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());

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

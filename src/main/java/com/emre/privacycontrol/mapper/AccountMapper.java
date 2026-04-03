package com.emre.privacycontrol.mapper;

import com.emre.privacycontrol.dto.request.AccountRequestDto;
import com.emre.privacycontrol.dto.response.AccountResponseDto;
import com.emre.privacycontrol.entity.AccountEntity;
import com.emre.privacycontrol.entity.PlatformEntity;
import com.emre.privacycontrol.entity.UserEntity;
import com.emre.privacycontrol.repository.PlatformRepository;
import com.emre.privacycontrol.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Component
public class AccountMapper {

    private final UserRepository userRepository;
    private final PlatformRepository platformRepository;

    public AccountMapper(UserRepository userRepository,
                         PlatformRepository platformRepository) {
        this.userRepository = userRepository;
        this.platformRepository = platformRepository;
    }

    // DTO -> Entity
    public AccountEntity toEntity(AccountRequestDto dto) {

        UserEntity user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        PlatformEntity platform = platformRepository.findById(dto.getPlatformId())
                .orElseThrow(() -> new RuntimeException("Platform not found"));

        AccountEntity entity = new AccountEntity();

        entity.setUser(user);
        entity.setPlatform(platform);
        entity.setUsername(dto.getUsername());
        entity.setEmailUsed(dto.getEmailUsed());
        entity.setPasswordLastUpdated(LocalDateTime.now());
        entity.setLastUsedDate(LocalDateTime.now());

        return entity;
    }

    // Entity -> DTO
    public AccountResponseDto toDto(AccountEntity entity) {

        AccountResponseDto dto = new AccountResponseDto();

        dto.setId(entity.getId());
        dto.setUserId(entity.getUser().getId());
        dto.setPlatformId(entity.getPlatform().getId());

        dto.setUsername(entity.getUsername());
        dto.setEmailUsed(entity.getEmailUsed());
        dto.setLastUsedDate(entity.getLastUsedDate());

        // 🔐 password info (safe)
        dto.setHasPassword(entity.getEncryptedPassword() != null);
        dto.setPasswordStrengthScore(entity.getPasswordStrengthScore());
        dto.setIsPasswordReused(entity.getIsPasswordReused());
        dto.setPasswordLastUpdated(entity.getPasswordLastUpdated());

        // relations
        if (entity.getPermissions() != null) {
            dto.setPermissionIds(
                    entity.getPermissions()
                            .stream()
                            .map(p -> p.getId())
                            .collect(Collectors.toList())
            );
        }

        if (entity.getExposures() != null) {
            dto.setExposureIds(
                    entity.getExposures()
                            .stream()
                            .map(e -> e.getId())
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }
}
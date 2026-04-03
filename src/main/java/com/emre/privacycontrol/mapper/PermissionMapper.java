package com.emre.privacycontrol.mapper;

import com.emre.privacycontrol.dto.request.PermissionRequestDto;
import com.emre.privacycontrol.dto.response.PermissionResponseDto;
import com.emre.privacycontrol.entity.AccountEntity;
import com.emre.privacycontrol.entity.PermissionEntity;
import com.emre.privacycontrol.repository.AccountRepository;
import org.springframework.stereotype.Component;

@Component
public class PermissionMapper {

    private final AccountRepository accountRepository;

    public PermissionMapper(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // DTO -> Entity
    public PermissionEntity toEntity(PermissionRequestDto dto) {

        AccountEntity account = accountRepository.findById(dto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        PermissionEntity entity = new PermissionEntity();
        entity.setAccount(account);
        entity.setPermissionType(dto.getPermissionType());

        return entity;
    }

    // Entity -> DTO
    public PermissionResponseDto toDto(PermissionEntity entity) {

        PermissionResponseDto dto = new PermissionResponseDto();

        dto.setId(entity.getId());
        dto.setAccountId(entity.getAccount().getId());
        dto.setPermissionType(entity.getPermissionType());

        return dto;
    }
}

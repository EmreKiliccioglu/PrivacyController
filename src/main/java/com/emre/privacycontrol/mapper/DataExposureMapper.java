package com.emre.privacycontrol.mapper;

import com.emre.privacycontrol.dto.request.DataExposureRequestDto;
import com.emre.privacycontrol.dto.response.DataExposureResponseDto;
import com.emre.privacycontrol.entity.AccountEntity;
import com.emre.privacycontrol.entity.DataExposureEntity;
import com.emre.privacycontrol.repository.AccountRepository;
import org.springframework.stereotype.Component;

@Component
public class DataExposureMapper {

    private final AccountRepository accountRepository;

    public DataExposureMapper(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // DTO -> Entity
    public DataExposureEntity toEntity(DataExposureRequestDto dto) {
        AccountEntity account = accountRepository.findById(dto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        DataExposureEntity entity = new DataExposureEntity();
        entity.setAccount(account);
        entity.setDataType(dto.getDataType());

        return entity;
    }

    // Entity -> DTO
    public DataExposureResponseDto toDto(DataExposureEntity entity) {
        DataExposureResponseDto dto = new DataExposureResponseDto();
        dto.setId(entity.getId());
        dto.setAccountId(entity.getAccount().getId());
        dto.setDataType(entity.getDataType());
        return dto;
    }
}
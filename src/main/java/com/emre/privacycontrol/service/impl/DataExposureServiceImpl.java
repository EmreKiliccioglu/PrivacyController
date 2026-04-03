package com.emre.privacycontrol.service.impl;

import com.emre.privacycontrol.dto.request.DataExposureRequestDto;
import com.emre.privacycontrol.dto.response.DataExposureResponseDto;
import com.emre.privacycontrol.entity.DataExposureEntity;
import com.emre.privacycontrol.mapper.DataExposureMapper;
import com.emre.privacycontrol.repository.DataExposureRepository;
import com.emre.privacycontrol.service.DataExposureService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DataExposureServiceImpl implements DataExposureService {

    private final DataExposureRepository dataExposureRepository;
    private final DataExposureMapper dataExposureMapper;

    public DataExposureServiceImpl(DataExposureRepository dataExposureRepository,
                                   DataExposureMapper dataExposureMapper) {
        this.dataExposureRepository = dataExposureRepository;
        this.dataExposureMapper = dataExposureMapper;
    }

    @Override
    public DataExposureResponseDto addDataExposure(DataExposureRequestDto request) {

        DataExposureEntity entity = dataExposureMapper.toEntity(request);

        DataExposureEntity saved = dataExposureRepository.save(entity);

        return dataExposureMapper.toDto(saved);
    }

    @Override
    public List<DataExposureResponseDto> getDataExposuresByAccount(Long accountId) {
        return dataExposureRepository.findByAccountId(accountId)
                .stream()
                .map(dataExposureMapper::toDto)
                .collect(Collectors.toList());
    }
}
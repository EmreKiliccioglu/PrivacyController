package com.emre.privacycontrol.service;

import com.emre.privacycontrol.dto.request.DataExposureRequestDto;
import com.emre.privacycontrol.dto.response.DataExposureResponseDto;

import java.util.List;

public interface DataExposureService {

    DataExposureResponseDto addDataExposure(DataExposureRequestDto request);

    List<DataExposureResponseDto> getDataExposuresByAccount(Long accountId);
}

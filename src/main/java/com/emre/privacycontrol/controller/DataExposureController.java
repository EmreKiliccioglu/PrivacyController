package com.emre.privacycontrol.controller;

import com.emre.privacycontrol.dto.request.DataExposureRequestDto;
import com.emre.privacycontrol.dto.response.DataExposureResponseDto;
import com.emre.privacycontrol.service.DataExposureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/data-exposures")
public class DataExposureController {

    private final DataExposureService dataExposureService;

    public DataExposureController(DataExposureService dataExposureService) {
        this.dataExposureService = dataExposureService;
    }

    // ADD DATA EXPOSURE
    @PostMapping
    public ResponseEntity<DataExposureResponseDto> addDataExposure(
            @RequestBody DataExposureRequestDto request) {
        return ResponseEntity.ok(dataExposureService.addDataExposure(request));
    }

    // GET BY ACCOUNT
    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<DataExposureResponseDto>> getByAccount(
            @PathVariable Long accountId) {
        return ResponseEntity.ok(dataExposureService.getDataExposuresByAccount(accountId));
    }
}

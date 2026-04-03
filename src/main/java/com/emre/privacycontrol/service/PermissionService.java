package com.emre.privacycontrol.service;

import com.emre.privacycontrol.dto.request.PermissionRequestDto;
import com.emre.privacycontrol.dto.response.PermissionResponseDto;

import java.util.List;

public interface PermissionService {

    PermissionResponseDto addPermission(PermissionRequestDto request);

    List<PermissionResponseDto> getPermissionsByAccount(Long accountId);
}
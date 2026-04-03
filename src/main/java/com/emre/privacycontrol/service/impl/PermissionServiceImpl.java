package com.emre.privacycontrol.service.impl;

import com.emre.privacycontrol.dto.request.PermissionRequestDto;
import com.emre.privacycontrol.dto.response.PermissionResponseDto;
import com.emre.privacycontrol.entity.PermissionEntity;
import com.emre.privacycontrol.mapper.PermissionMapper;
import com.emre.privacycontrol.repository.PermissionRepository;
import com.emre.privacycontrol.service.PermissionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    public PermissionServiceImpl(PermissionRepository permissionRepository,
                                 PermissionMapper permissionMapper) {
        this.permissionRepository = permissionRepository;
        this.permissionMapper = permissionMapper;
    }

    @Override
    public PermissionResponseDto addPermission(PermissionRequestDto request) {

        PermissionEntity entity = permissionMapper.toEntity(request);

        PermissionEntity saved = permissionRepository.save(entity);

        return permissionMapper.toDto(saved);
    }

    @Override
    public List<PermissionResponseDto> getPermissionsByAccount(Long accountId) {

        return permissionRepository.findByAccountId(accountId)
                .stream()
                .map(permissionMapper::toDto)
                .collect(Collectors.toList());
    }
}

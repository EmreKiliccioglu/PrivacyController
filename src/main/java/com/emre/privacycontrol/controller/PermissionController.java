package com.emre.privacycontrol.controller;

import com.emre.privacycontrol.dto.request.PermissionRequestDto;
import com.emre.privacycontrol.dto.response.PermissionResponseDto;
import com.emre.privacycontrol.service.PermissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permissions")
public class PermissionController {

    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    // ADD PERMISSION
    @PostMapping
    public ResponseEntity<PermissionResponseDto> addPermission(
            @RequestBody PermissionRequestDto request) {

        return ResponseEntity.ok(permissionService.addPermission(request));
    }

    // GET BY ACCOUNT
    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<PermissionResponseDto>> getByAccount(
            @PathVariable Long accountId) {

        return ResponseEntity.ok(
                permissionService.getPermissionsByAccount(accountId)
        );
    }
}
package com.emre.privacycontrol.dto.response;

import com.emre.privacycontrol.common.enums.PermissionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PermissionResponseDto {

    private Long id;
    private Long accountId;
    private PermissionType permissionType;
}

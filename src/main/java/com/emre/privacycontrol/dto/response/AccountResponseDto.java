package com.emre.privacycontrol.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponseDto {

    private Long id;
    private Long userId;
    private Long platformId;

    private String username;
    private String emailUsed;

    private LocalDateTime lastUsedDate;

    private Boolean hasPassword;

    private Integer passwordStrengthScore;

    private Boolean isPasswordReused;

    private LocalDateTime passwordLastUpdated;

    private List<Long> permissionIds;
    private List<Long> exposureIds;
}

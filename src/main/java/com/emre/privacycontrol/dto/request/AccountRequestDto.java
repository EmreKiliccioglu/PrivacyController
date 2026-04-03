package com.emre.privacycontrol.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequestDto {

    @NotNull
    private Long userId;

    @NotNull
    private Long platformId;

    @NotBlank
    private String username;

    private String emailUsed;

    @NotBlank
    private String encryptedPassword;
}

package com.emre.privacycontrol.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlatformRequestDto {

    @NotBlank
    private String name;

    private String websiteUrl;

    private String category;
}

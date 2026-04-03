package com.emre.privacycontrol.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlatformResponseDto {

    private Long id;
    private String name;
    private String websiteUrl;
    private String category;

    private List<Long> accountIds;
}

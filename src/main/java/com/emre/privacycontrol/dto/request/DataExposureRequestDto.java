package com.emre.privacycontrol.dto.request;

import com.emre.privacycontrol.common.enums.DataType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DataExposureRequestDto {

    @NotNull
    private Long accountId;

    @NotNull
    private DataType dataType;
}

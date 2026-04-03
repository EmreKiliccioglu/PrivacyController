package com.emre.privacycontrol.dto.response;

import com.emre.privacycontrol.common.enums.DataType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DataExposureResponseDto {

    private Long id;
    private Long accountId;
    private DataType dataType;
}

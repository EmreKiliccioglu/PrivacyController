package com.emre.privacycontrol.entity;

import com.emre.privacycontrol.common.enums.DataType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "data_exposures")
@Getter
@Setter
public class DataExposureEntity extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "account_id")
    private AccountEntity account;

    @Enumerated(EnumType.STRING)
    private DataType dataType;
}
package com.emre.privacycontrol.entity;
import com.emre.privacycontrol.common.enums.PermissionType;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "permissions")
@Getter
@Setter
public class PermissionEntity extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "account_id")
    private AccountEntity account;

    @Enumerated(EnumType.STRING)
    private PermissionType permissionType;
}
package com.emre.privacycontrol.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "accounts")
@Getter
@Setter
public class AccountEntity extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "platform_id")
    private PlatformEntity platform;

    private String username;

    private String emailUsed;

    private String encryptedPassword;

    private Integer passwordStrengthScore;

    private Boolean isPasswordReused;

    private LocalDateTime passwordLastUpdated;

    private LocalDateTime lastUsedDate;

    @OneToMany(mappedBy = "account")
    private List<PermissionEntity> permissions;

    @OneToMany(mappedBy = "account")
    private List<DataExposureEntity> exposures;
}

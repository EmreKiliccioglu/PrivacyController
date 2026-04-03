package com.emre.privacycontrol.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "platforms")
@Getter
@Setter
public class PlatformEntity extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    private String websiteUrl;

    private String category;

    @OneToMany(mappedBy = "platform")
    private List<AccountEntity> accounts;
}
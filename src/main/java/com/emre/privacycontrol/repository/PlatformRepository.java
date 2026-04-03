package com.emre.privacycontrol.repository;

import com.emre.privacycontrol.entity.PlatformEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlatformRepository extends JpaRepository<PlatformEntity, Long> {

    Optional<PlatformEntity> findByName(String name);

    boolean existsByName(String name);
}
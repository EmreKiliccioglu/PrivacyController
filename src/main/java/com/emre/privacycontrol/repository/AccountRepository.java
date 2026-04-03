package com.emre.privacycontrol.repository;

import com.emre.privacycontrol.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, Long> {

    List<AccountEntity> findByUserId(Long userId);

    boolean existsByUserIdAndEncryptedPassword(Long userId, String encryptedPassword);
}

package com.emre.privacycontrol.repository;

import com.emre.privacycontrol.entity.DataExposureEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DataExposureRepository extends JpaRepository<DataExposureEntity, Long> {

    List<DataExposureEntity> findByAccountId(Long accountId);
}

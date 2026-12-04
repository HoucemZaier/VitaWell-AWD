
package com.vitawell.sleeptracking.repository;

import com.vitawell.sleeptracking.document.SleepRecord;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SleepRecordRepository
        extends MongoRepository<SleepRecord, String> {

    // Rechercher les enregistrements d'un utilisateur
    List<SleepRecord> findByUserId(String userId);

    // Rechercher les enregistrements par qualité
    List<SleepRecord> findByUserIdAndQuality(
            String userId,
            String quality
    );

    // Rechercher les enregistrements entre deux dates
    List<SleepRecord> findByUserIdAndBedTimeBetween(
            String userId,
            LocalDateTime start,
            LocalDateTime end
    );
}

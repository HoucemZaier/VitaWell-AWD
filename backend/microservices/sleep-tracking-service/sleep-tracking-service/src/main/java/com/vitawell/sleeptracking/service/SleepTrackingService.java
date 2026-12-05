package com.vitawell.sleeptracking.service;



import com.vitawell.sleeptracking.document.SleepRecord;

import com.vitawell.sleeptracking.repository.SleepRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class SleepTrackingService {

    private final SleepRecordRepository sleepRecordRepository;

    // Injection du repository
    public SleepTrackingService(
            SleepRecordRepository sleepRecordRepository) {
        this.sleepRecordRepository = sleepRecordRepository;
    }

    // Vérifier et calculer la durée du sommeil
    private long calculateDuration(
            LocalDateTime bedTime,
            LocalDateTime wakeUpTime) {

        if (bedTime == null || wakeUpTime == null) {
            throw new ResponseStatusException(
                    BAD_REQUEST,
                    "Bed time and wake up time are required"
            );
        }

        if (!wakeUpTime.isAfter(bedTime)) {
            throw new ResponseStatusException(
                    BAD_REQUEST,
                    "Wake up time must be after bed time"
            );
        }

        return Duration.between(bedTime, wakeUpTime)
                .toMinutes();
    }

    // CREATE : créer un enregistrement
    public SleepRecord createSleepRecord(
            SleepRecord sleepRecord) {

        if (sleepRecord.getUserId() == null
                || sleepRecord.getUserId().isBlank()) {
            throw new ResponseStatusException(
                    BAD_REQUEST,
                    "User ID is required"
            );
        }

        sleepRecord.setId(null);

        long duration = calculateDuration(
                sleepRecord.getBedTime(),
                sleepRecord.getWakeUpTime()
        );

        sleepRecord.setDurationMinutes(duration);

        return sleepRecordRepository.save(sleepRecord);
    }

    // READ : récupérer tous les enregistrements
    public List<SleepRecord> getAllSleepRecords() {
        return sleepRecordRepository.findAll();
    }

    // READ : rechercher par ID
    public SleepRecord getSleepRecordById(String id) {

        return sleepRecordRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                NOT_FOUND,
                                "Sleep record not found with id: " + id
                        )
                );
    }

    // READ : récupérer l'historique d'un utilisateur
    public List<SleepRecord> getSleepRecordsByUser(
            String userId) {

        return sleepRecordRepository.findByUserId(userId);
    }

    // READ : rechercher par qualité
    public List<SleepRecord> getSleepRecordsByQuality(
            String userId,
            String quality) {

        return sleepRecordRepository
                .findByUserIdAndQuality(userId, quality);
    }

    // READ : rechercher par période
    public List<SleepRecord> getSleepRecordsByPeriod(
            String userId,
            LocalDateTime start,
            LocalDateTime end) {

        if (start == null || end == null || end.isBefore(start)) {
            throw new ResponseStatusException(
                    BAD_REQUEST,
                    "Invalid date range"
            );
        }

        return sleepRecordRepository
                .findByUserIdAndBedTimeBetween(userId, start, end);
    }

    // UPDATE : modifier un enregistrement
    public SleepRecord updateSleepRecord(
            String id,
            SleepRecord updatedRecord) {

        SleepRecord existingRecord =
                getSleepRecordById(id);

        if (updatedRecord.getUserId() == null
                || updatedRecord.getUserId().isBlank()) {
            throw new ResponseStatusException(
                    BAD_REQUEST,
                    "User ID is required"
            );
        }

        long duration = calculateDuration(
                updatedRecord.getBedTime(),
                updatedRecord.getWakeUpTime()
        );

        updatedRecord.setId(existingRecord.getId());

        updatedRecord.setDurationMinutes(duration);

        return sleepRecordRepository.save(updatedRecord);
    }

    // DELETE : supprimer un enregistrement
    public void deleteSleepRecord(String id) {

        SleepRecord existingRecord =
                getSleepRecordById(id);

        sleepRecordRepository.delete(existingRecord);
    }

}


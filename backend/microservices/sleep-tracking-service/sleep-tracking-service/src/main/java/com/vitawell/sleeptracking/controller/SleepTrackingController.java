
package com.vitawell.sleeptracking.controller;

import com.vitawell.sleeptracking.document.SleepRecord;
import com.vitawell.sleeptracking.service.SleepTrackingService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sleep-records")
public class SleepTrackingController {

    private final SleepTrackingService sleepTrackingService;

    // Injection du service
    public SleepTrackingController(
            SleepTrackingService sleepTrackingService) {
        this.sleepTrackingService = sleepTrackingService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<SleepRecord> createSleepRecord(
            @RequestBody SleepRecord sleepRecord) {

        SleepRecord createdRecord =
                sleepTrackingService.createSleepRecord(sleepRecord);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdRecord);
    }

    // READ : récupérer tous les enregistrements
    @GetMapping
    public ResponseEntity<List<SleepRecord>> getAllSleepRecords() {

        return ResponseEntity.ok(
                sleepTrackingService.getAllSleepRecords()
        );
    }

    // READ : récupérer un enregistrement par ID
    @GetMapping("/{id}")
    public ResponseEntity<SleepRecord> getSleepRecordById(
            @PathVariable String id) {

        return ResponseEntity.ok(
                sleepTrackingService.getSleepRecordById(id)
        );
    }

    // READ : récupérer l'historique d'un utilisateur
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SleepRecord>> getSleepRecordsByUser(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                sleepTrackingService.getSleepRecordsByUser(userId)
        );
    }

    // READ : rechercher par qualité
    @GetMapping("/user/{userId}/quality/{quality}")
    public ResponseEntity<List<SleepRecord>>
    getSleepRecordsByQuality(
            @PathVariable String userId,
            @PathVariable String quality) {

        return ResponseEntity.ok(
                sleepTrackingService
                        .getSleepRecordsByQuality(userId, quality)
        );
    }

    // READ : rechercher par période
    @GetMapping("/user/{userId}/period")
    public ResponseEntity<List<SleepRecord>>
    getSleepRecordsByPeriod(
            @PathVariable String userId,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime end) {

        return ResponseEntity.ok(
                sleepTrackingService
                        .getSleepRecordsByPeriod(userId, start, end)
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<SleepRecord> updateSleepRecord(
            @PathVariable String id,
            @RequestBody SleepRecord updatedRecord) {

        return ResponseEntity.ok(
                sleepTrackingService
                        .updateSleepRecord(id, updatedRecord)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSleepRecord(
            @PathVariable String id) {

        sleepTrackingService.deleteSleepRecord(id);

        return ResponseEntity.noContent().build();
    }
}

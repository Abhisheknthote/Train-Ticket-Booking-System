package com.irctc.onlinetrainticketbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.irctc.onlinetrainticketbooking.dto.Train;
import com.irctc.onlinetrainticketbooking.service.TrainService;

@RestController
@RequestMapping("/train")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class TrainController {

    @Autowired
    private TrainService trainService;

    // ✅ Save Train (No session check)
    @PostMapping("/saveTrain")
    public ResponseEntity<?> saveTrain(@RequestBody Train train) {
        // Validation for totalSeats and numberOfSeats
        if (train.getTotalSeats() == null || train.getNumberOfSeats() == null) {
            return ResponseEntity.badRequest().body("❌ Please provide both totalSeats and numberOfSeats.");
        }

        if (train.getNumberOfSeats() > train.getTotalSeats()) {
            return ResponseEntity.badRequest().body("❌ numberOfSeats cannot exceed totalSeats.");
        }

        // Optional: Set numberOfSeats = totalSeats if not already set
        if (train.getNumberOfSeats() == 0) {
            train.setNumberOfSeats(train.getTotalSeats());
        }

        Train savedTrain = trainService.saveTrain(train);
        return ResponseEntity.ok("✅ Train saved successfully with Train Number: " + savedTrain.getTrainNumber());
    }


    // ✅ Get All Trains
    @GetMapping("/getAll")
    public ResponseEntity<List<Train>> getAllTrains() {
        return ResponseEntity.ok(trainService.getAllTrains());
    }

    // ✅ Get Train by Train Number
    @GetMapping("/get/{trainNumber}")
    public ResponseEntity<Train> getTrainByNumber(@PathVariable long trainNumber) {
        Train train = trainService.getTrainByNumber(trainNumber);
        return train != null ? ResponseEntity.ok(train) : ResponseEntity.notFound().build();
    }

    // ✅ Update Train (No session check)
    @PutMapping("/update/{trainNumber}")
    public ResponseEntity<?> updateTrain(@PathVariable long trainNumber, @RequestBody Train train) {
        String result = trainService.updateTrain(trainNumber, train);
        return ResponseEntity.ok(result);
    }

    // ✅ Delete Train (No session check)
    @DeleteMapping("/delete/{trainNumber}")
    public ResponseEntity<?> deleteTrain(@PathVariable long trainNumber) {
        String result = trainService.deleteTrain(trainNumber);
        return ResponseEntity.ok(result);
    }

    // ✅ Search Trains by Source and Destination
 // ✅ Search Trains by Source and Destination
    @GetMapping("/search")
    public ResponseEntity<List<Train>> searchTrains(@RequestParam String source, @RequestParam String destination) {
        return ResponseEntity.ok(trainService.searchTrains(source, destination));
    }



}

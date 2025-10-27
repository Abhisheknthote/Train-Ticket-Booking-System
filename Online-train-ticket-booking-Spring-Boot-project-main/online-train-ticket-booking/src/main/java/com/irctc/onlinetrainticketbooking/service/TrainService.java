package com.irctc.onlinetrainticketbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.irctc.onlinetrainticketbooking.dto.Train;
import com.irctc.onlinetrainticketbooking.repository.TrainRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class TrainService {

    @Autowired
    private TrainRepository trainRepository;

    @Autowired
    private HttpSession httpSession;

    // ✅ Save Train with validation
    public Train saveTrain(Train train) {
        if (train.getTrainName() == null || train.getTrainSource() == null || train.getTrainDestination() == null) {
            throw new IllegalArgumentException("Train name, source, and destination must not be null.");
        }

        if (train.getNumberOfSeats() == null || train.getNumberOfSeats() <= 0) {
            throw new IllegalArgumentException("Number of seats must not be null or less than or equal to 0.");
        }

        // If totalSeats is not set, initialize it equal to numberOfSeats
        if (train.getTotalSeats() == null || train.getTotalSeats() <= 0) {
            train.setTotalSeats(train.getNumberOfSeats());
        }

        return trainRepository.save(train);
    }

    // ✅ Update Train
    public String updateTrain(long trainNumber, Train updatedTrain) {
        Train existingTrain = trainRepository.findById((int) trainNumber).orElse(null);
        if (existingTrain == null) {
            return "Train not found.";
        }

        if (updatedTrain.getTrainName() == null || updatedTrain.getTrainSource() == null || updatedTrain.getTrainDestination() == null) {
            return "Train name, source, and destination must not be null.";
        }

        if (updatedTrain.getNumberOfSeats() == null || updatedTrain.getNumberOfSeats() <= 0) {
            return "Number of seats must not be null or less than or equal to 0.";
        }

        // Update details
        existingTrain.setTrainName(updatedTrain.getTrainName());
        existingTrain.setTrainSource(updatedTrain.getTrainSource());
        existingTrain.setTrainDestination(updatedTrain.getTrainDestination());
        existingTrain.setArrivalTime(updatedTrain.getArrivalTime());
        existingTrain.setDepartureTime(updatedTrain.getDepartureTime());
        existingTrain.setNumberOfSeats(updatedTrain.getNumberOfSeats());

        // Keep totalSeats consistent
        if (updatedTrain.getTotalSeats() != null && updatedTrain.getTotalSeats() > 0) {
            existingTrain.setTotalSeats(updatedTrain.getTotalSeats());
        } else {
            existingTrain.setTotalSeats(updatedTrain.getNumberOfSeats());
        }

        trainRepository.save(existingTrain);
        return "Train updated successfully.";
    }

    // ✅ Delete Train
    public String deleteTrain(long trainNumber) {
        if (trainRepository.existsById((int) trainNumber)) {
            trainRepository.deleteById((int) trainNumber);
            return "Train deleted successfully.";
        } else {
            return "Train not found.";
        }
    }

    // ✅ Get All Trains
    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }

    // ✅ Get Train by Number
    public Train getTrainByNumber(long trainNumber) {
        return trainRepository.findById((int) trainNumber).orElse(null);
    }

    // ✅ Search Trains by Source & Destination
    public List<Train> searchTrains(String source, String destination) {
        return trainRepository.findByTrainSourceIgnoreCaseAndTrainDestinationIgnoreCase(source, destination);
    }
}

package com.irctc.onlinetrainticketbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.irctc.onlinetrainticketbooking.dto.Train;
import com.irctc.onlinetrainticketbooking.repository.TrainRepository;

@Repository
public class TrainDao {

    @Autowired
    private TrainRepository trainRepository;

    public Train insertTrain(Train train) {
        return trainRepository.save(train);
    }

    public Train updateTrain(Train train, int trainNumber) {
        Optional<Train> optional = trainRepository.findById(trainNumber);
        if (optional.isPresent()) {
            train.setTrainNumber(trainNumber);
            return trainRepository.save(train);
        }
        return null;
    }

    public String deleteTrain(int trainNumber) {
        if (trainRepository.existsById(trainNumber)) {
            trainRepository.deleteById(trainNumber);
            return "Train deleted successfully.";
        } else {
            return "Train not found.";
        }
    }

    public List<Train> getAllTrainDetails() {
        return trainRepository.findAll();
    }

    public Train getTrainByNumber(int trainNumber) {
        return trainRepository.findById(trainNumber).orElse(null);
    }
}

package com.irctc.onlinetrainticketbooking.repository;

import com.irctc.onlinetrainticketbooking.dto.Train;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainRepository extends JpaRepository<Train, Integer> {

    // Find all trains from source to destination
    List<Train> findByTrainSourceIgnoreCaseAndTrainDestinationIgnoreCase(String trainSource, String trainDestination);

    // Find specific train by number + route
    Train findByTrainNumberAndTrainSourceIgnoreCaseAndTrainDestinationIgnoreCase(int trainNumber, String trainSource, String trainDestination);

    // ✅✅ ADD THIS:
    Train findByTrainNumber(int trainNumber);
}

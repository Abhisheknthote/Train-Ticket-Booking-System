package com.irctc.onlinetrainticketbooking.repository;

import com.irctc.onlinetrainticketbooking.dto.BookTrain;
import com.irctc.onlinetrainticketbooking.dto.Train;
import com.irctc.onlinetrainticketbooking.dto.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookTrainRepository extends JpaRepository<BookTrain, Integer> {

    List<BookTrain> findByUser(User user);

    List<BookTrain> findByTrainAndJourneyDate(Train train, LocalDate journeyDate);

    List<BookTrain> findByUserIsNull();

    BookTrain findByPnrNumber(Long pnrNumber);

    List<BookTrain> findByUserUserId(int userId);

    List<BookTrain> findByTrainTrainNumber(int trainNumber);
    List<BookTrain> findAll();

}

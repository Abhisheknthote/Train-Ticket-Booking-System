package com.irctc.onlinetrainticketbooking.service;

import com.irctc.onlinetrainticketbooking.dto.BookTrain;
import com.irctc.onlinetrainticketbooking.dto.Train;
import com.irctc.onlinetrainticketbooking.dto.User;
import com.irctc.onlinetrainticketbooking.repository.BookTrainRepository;
import com.irctc.onlinetrainticketbooking.repository.TrainRepository;
import com.irctc.onlinetrainticketbooking.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class BookTrainService {

    @Autowired
    private BookTrainRepository bookTrainRepository;

    @Autowired
    private TrainRepository trainRepository;

    @Autowired
    private UserRepository userRepository;

    private int generatePNR() {
        return new Random().nextInt(900000) + 100000;
    }

    private int getPriceByTicketType(String ticketType) {
        return switch (ticketType.toLowerCase()) {
            case "sleeper" -> 150;
            case "ac" -> 300;
            case "second sitting" -> 100;
            default -> 200;
        };
    }

    private String generateSeatNumbers(int count, int startFrom) {
        List<String> seatList = new ArrayList<>();
        for (int i = startFrom + 1; i <= startFrom + count; i++) {
            seatList.add("S" + i);
        }
        return String.join(",", seatList);
    }

    // ✅ Book ticket for logged-in user
    public BookTrain bookTrainTicket(String source, String destination, int trainNumber, int userId,
                                     String passengerName, LocalDate journeyDate, String ticketType, int ticketCount,
                                     int age, String gender, String category) {

        Train train = trainRepository.findByTrainNumber(trainNumber);
        User user = userRepository.findById((long) userId).orElse(null);

        if (train == null || user == null) {
            throw new IllegalArgumentException("Train or user not found.");
        }

        if (train.getNumberOfSeats() == null || train.getTotalSeats() == null) {
            throw new IllegalStateException("Train seat details not set.");
        }

        if (train.getNumberOfSeats() < ticketCount) {
            throw new IllegalArgumentException("Not enough seats available.");
        }

        int remainingSeats = train.getNumberOfSeats() - ticketCount;
        int allocatedFromSeat = train.getTotalSeats() - train.getNumberOfSeats();

        BookTrain booking = new BookTrain();
        booking.setPnrNumber(generatePNR());
        booking.setPassengerName(passengerName);
        booking.setUser(user);
        booking.setTrain(train);
        booking.setSource(source);
        booking.setDestination(destination);
        booking.setDepartureTime(train.getDepartureTime());
        booking.setArrivalTime(train.getArrivalTime());
        booking.setJourneyDate(journeyDate);
        booking.setSeatNumbers(generateSeatNumbers(ticketCount, allocatedFromSeat));
        booking.setTicketType(ticketType);
        booking.setTicketCount(ticketCount);
        booking.setAge(age);
        booking.setGender(gender);
        booking.setCategory(category);
        booking.setPrice(getPriceByTicketType(ticketType) * ticketCount);

        train.setNumberOfSeats(remainingSeats);
        trainRepository.save(train);

        return bookTrainRepository.save(booking);
    }

    // ✅ Book ticket for guest user (no login)
    public BookTrain bookTrainTicketGuest(String source, String destination, int trainNumber,
                                          String passengerName, LocalDate journeyDate, String ticketType, int ticketCount,
                                          int age, String gender, String category) {

        Train train = trainRepository.findByTrainNumber(trainNumber);
        if (train == null) {
            throw new IllegalArgumentException("Train not found.");
        }

        if (train.getNumberOfSeats() == null || train.getTotalSeats() == null) {
            throw new IllegalStateException("Train seat details not set.");
        }

        if (train.getNumberOfSeats() < ticketCount) {
            throw new IllegalArgumentException("Not enough seats available.");
        }

        int remainingSeats = train.getNumberOfSeats() - ticketCount;
        int allocatedFromSeat = train.getTotalSeats() - train.getNumberOfSeats();

        BookTrain booking = new BookTrain();
        booking.setPnrNumber(generatePNR());
        booking.setPassengerName(passengerName);
        booking.setTrain(train);
        booking.setSource(source);
        booking.setDestination(destination);
        booking.setDepartureTime(train.getDepartureTime());
        booking.setArrivalTime(train.getArrivalTime());
        booking.setJourneyDate(journeyDate);
        booking.setSeatNumbers(generateSeatNumbers(ticketCount, allocatedFromSeat));
        booking.setTicketType(ticketType);
        booking.setTicketCount(ticketCount);
        booking.setAge(age);
        booking.setGender(gender);
        booking.setCategory(category);
        booking.setPrice(getPriceByTicketType(ticketType) * ticketCount);

        train.setNumberOfSeats(remainingSeats);
        trainRepository.save(train);

        return bookTrainRepository.save(booking);
    }

    // ✅ Get bookings for a specific user
    public List<BookTrain> viewBookingByUser(int userId) {
        return bookTrainRepository.findByUserUserId(userId);
    }

    // ✅ Get bookings by train number
    public List<BookTrain> viewBookingByTrainNumber(int trainNumber) {
        return bookTrainRepository.findByTrainTrainNumber(trainNumber);
    }

    // ✅ Get booking by PNR
    public BookTrain getBookingByPnr(Long pnrNumber) {
        return bookTrainRepository.findByPnrNumber(pnrNumber);
    }

    // ✅ Cancel booking by PNR
    public String cancelBooking(Long pnrNumber) {
        BookTrain booking = bookTrainRepository.findByPnrNumber(pnrNumber);
        if (booking != null) {
            Train train = booking.getTrain();
            int ticketCount = booking.getTicketCount();

            if (train.getNumberOfSeats() == null) {
                train.setNumberOfSeats(ticketCount);
            } else {
                int updatedSeats = train.getNumberOfSeats() + ticketCount;
                train.setNumberOfSeats(Math.min(updatedSeats, train.getTotalSeats()));
            }

            trainRepository.save(train);
            bookTrainRepository.delete(booking);
            return "Booking cancelled successfully for PNR: " + pnrNumber;
        } else {
            return "Booking not found for PNR: " + pnrNumber;
        }
    }

    // ✅ NEW: Get all bookings (admin)
    public List<BookTrain> getAllBookings() {
        return bookTrainRepository.findAll();
    }
}

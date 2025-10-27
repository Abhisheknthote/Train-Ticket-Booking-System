package com.irctc.onlinetrainticketbooking.controller;

import com.irctc.onlinetrainticketbooking.dto.BookTrain;
import com.irctc.onlinetrainticketbooking.service.BookTrainService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/bookTrain")
@CrossOrigin(origins = "http://localhost:3000")
public class BookTrainController {

    @Autowired
    private BookTrainService bookTrainService;

    // ✅ Book ticket (user)
    @PostMapping("/bookTrainTicket/{source}/{destination}/{trainNumber}")
    public BookTrain bookTrainTicket(
            @PathVariable String source,
            @PathVariable String destination,
            @PathVariable int trainNumber,
            @RequestParam int userId,
            @RequestParam String passengerName,
            @RequestParam String journeyDate,
            @RequestParam String ticketType,
            @RequestParam int ticketCount,
            @RequestParam int age,
            @RequestParam String gender,
            @RequestParam String category
    ) {
        return bookTrainService.bookTrainTicket(source, destination, trainNumber, userId,
                passengerName, LocalDate.parse(journeyDate), ticketType, ticketCount,
                age, gender, category);
    }

    // ✅ Book ticket (guest user - no login)
    @PostMapping("/bookTrainTicketGuest/{source}/{destination}/{trainNumber}")
    public BookTrain bookTrainTicketGuest(
            @PathVariable String source,
            @PathVariable String destination,
            @PathVariable int trainNumber,
            @RequestParam String passengerName,
            @RequestParam String journeyDate,
            @RequestParam String ticketType,
            @RequestParam int ticketCount,
            @RequestParam int age,
            @RequestParam String gender,
            @RequestParam String category
    ) {
        return bookTrainService.bookTrainTicketGuest(source, destination, trainNumber,
                passengerName, LocalDate.parse(journeyDate), ticketType, ticketCount,
                age, gender, category);
    }

    // ✅ Get all bookings for user
    @GetMapping("/viewBookingByUser/{userId}")
    public List<BookTrain> viewBookingByUser(@PathVariable int userId) {
        return bookTrainService.viewBookingByUser(userId);
    }

    // ✅ Get bookings by train number
    @GetMapping("/viewBookingByTrainNumber/{trainNumber}")
    public List<BookTrain> viewBookingByTrainNumber(@PathVariable int trainNumber) {
        return bookTrainService.viewBookingByTrainNumber(trainNumber);
    }

    // ✅ Get booking by PNR
    @GetMapping("/pnr/{pnrNumber}")
    public BookTrain getBookingByPnr(@PathVariable Long pnrNumber) {
        return bookTrainService.getBookingByPnr(pnrNumber);
    }

    // ✅ Cancel booking by PNR
    @DeleteMapping("/cancel/{pnrNumber}")
    public String cancelBooking(@PathVariable Long pnrNumber) {
        return bookTrainService.cancelBooking(pnrNumber);
    }
    @GetMapping("/getAllBookings")
    public List<BookTrain> getAllBookings() {
        return bookTrainService.getAllBookings();
    }
}

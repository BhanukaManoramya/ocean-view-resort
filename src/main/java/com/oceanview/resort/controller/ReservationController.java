package com.oceanview.resort.controller;

import com.oceanview.resort.entity.Reservation;
import com.oceanview.resort.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    // Manual constructor instead of Lombok
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public ResponseEntity<?> addReservation(@Valid @RequestBody Reservation reservation) {
        return ResponseEntity.ok(reservationService.addReservation(reservation));
    }

    @GetMapping("/{number}")
    public ResponseEntity<?> getReservation(@PathVariable String number) {
        return ResponseEntity.ok(reservationService.getReservation(number));
    }

    @GetMapping("/help")
    public String help() {
        return "POST /api/reservations to create booking | GET /api/reservations/{reservationNumber} to view booking";
    }
    
    
}
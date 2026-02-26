package com.oceanview.resort.service;

import com.oceanview.resort.entity.Reservation;

import com.oceanview.resort.factory.RoomFactory;
import com.oceanview.resort.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomFactory roomFactory;

    public ReservationService(ReservationRepository reservationRepository,
                              RoomFactory roomFactory) {
        this.reservationRepository = reservationRepository;
        this.roomFactory = roomFactory;
    }

    public Reservation addReservation(Reservation reservation) {

        long nights = ChronoUnit.DAYS.between(
                reservation.getCheckInDate(),
                reservation.getCheckOutDate()
        );

        if (nights <= 0) {
            throw new RuntimeException("Check-out date must be after check-in date");
        }

        double rate = roomFactory.getRoomRate(reservation.getRoomType());

        reservation.setTotalAmount(nights * rate);
        reservation.setReservationNumber(UUID.randomUUID().toString());

        return reservationRepository.save(reservation);
    }

    public Reservation getReservation(String number) {
        return reservationRepository
                .findByReservationNumber(number)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }
}
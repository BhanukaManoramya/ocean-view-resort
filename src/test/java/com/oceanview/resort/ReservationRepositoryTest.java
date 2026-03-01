package com.oceanview.resort;

import com.oceanview.resort.entity.Reservation;
import com.oceanview.resort.repository.ReservationRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservationRepository;

    @BeforeEach
    void setup() {
        reservationRepository.deleteAll();

        Reservation reservation = new Reservation();
        reservation.setGuestName("Database Test User");
        reservation.setRoomType("DELUXE");
        reservation.setCheckInDate(LocalDate.of(2026, 6, 1));
        reservation.setCheckOutDate(LocalDate.of(2026, 6, 3));
        reservation.setContactNumber("0711111111");
        reservation.setTotalAmount(8000);
        reservation.setReservationNumber("DB1001");

        reservationRepository.save(reservation);
    }

    @Test
    void testRetrieveReservationsFromDatabase() {

        List<Reservation> reservations = reservationRepository.findAll();

        assertNotNull(reservations);
        assertEquals(1, reservations.size());

        Reservation saved = reservations.get(0);
        assertEquals("Database Test User", saved.getGuestName());
        assertEquals("DELUXE", saved.getRoomType());
        assertEquals("DB1001", saved.getReservationNumber());
    }
}
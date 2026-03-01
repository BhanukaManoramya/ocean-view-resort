package com.oceanview.resort;

import com.oceanview.resort.entity.Reservation;
import com.oceanview.resort.factory.RoomFactory;
import com.oceanview.resort.repository.ReservationRepository;
import com.oceanview.resort.service.ReservationService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private RoomFactory roomFactory;

    @InjectMocks
    private ReservationService reservationService;

   /* @Test
    void testAddReservation_Success() {

        Reservation reservation = new Reservation();
        reservation.setGuestName("Test User");
        reservation.setContactNumber("0771234567");
        reservation.setAddress("Colombo");
        reservation.setRoomType("DELUXE");
        reservation.setCheckInDate(LocalDate.of(2026, 5, 10));
        reservation.setCheckOutDate(LocalDate.of(2026, 5, 12)); // 2 nights

        when(roomFactory.getRoomRate("DELUXE")).thenReturn(5000.0);
        when(reservationRepository.save(any(Reservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Reservation saved = reservationService.addReservation(reservation);

        assertNotNull(saved.getReservationNumber());
        assertEquals(10000.0, saved.getTotalAmount()); // 2 nights * 5000

        verify(reservationRepository, times(1)).save(reservation);
    }

    @Test
    void testAddReservation_InvalidDateRange() {

        Reservation reservation = new Reservation();
        reservation.setGuestName("Test User");
        reservation.setContactNumber("0771234567");
        reservation.setAddress("Colombo");
        reservation.setRoomType("DELUXE");
        reservation.setCheckInDate(LocalDate.of(2026, 5, 10));
        reservation.setCheckOutDate(LocalDate.of(2026, 5, 9)); // ❌ invalid
        

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> reservationService.addReservation(reservation)
        );

        assertEquals("Check-out date must be after check-in date",
                exception.getMessage());

        verify(reservationRepository, never()).save(any());
    }

    @Test
    void testGetReservation_Success() {

        Reservation reservation = new Reservation();
        reservation.setReservationNumber("ABC123");

        when(reservationRepository.findByReservationNumber("ABC123"))
                .thenReturn(Optional.of(reservation));

        Reservation result = reservationService.getReservation("ABC123");

        assertEquals("ABC123", result.getReservationNumber());
    }

    @Test
    void testGetReservation_NotFound() {

        when(reservationRepository.findByReservationNumber("XYZ"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> reservationService.getReservation("XYZ")
        );

        assertEquals("Reservation not found",
                exception.getMessage());
    }*/
    
    @Test
    void testBillingLogic_CorrectAmountCalculation() {

        Reservation reservation = new Reservation();
        reservation.setGuestName("Billing Test");
        reservation.setRoomType("DELUXE");

        reservation.setCheckInDate(LocalDate.of(2026, 6, 1));
        reservation.setCheckOutDate(LocalDate.of(2026, 6, 4)); // 3 nights

        reservation.setContactNumber("0771234567");

        // Mock room rate
        when(roomFactory.getRoomRate("DELUXE"))
                .thenReturn(4000.0);

        // Mock save behavior
        when(reservationRepository.save(any(Reservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Reservation saved = reservationService.addReservation(reservation);

        // 3 nights * 4000 = 12000
        assertEquals(12000.0, saved.getTotalAmount());

        verify(reservationRepository, times(1)).save(reservation);
    }
}
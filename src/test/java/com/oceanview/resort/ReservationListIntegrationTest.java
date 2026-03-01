package com.oceanview.resort;

import com.oceanview.resort.entity.Reservation;
import com.oceanview.resort.repository.ReservationRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;

@SpringBootTest
@AutoConfigureMockMvc
class ReservationListIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ReservationRepository reservationRepository;

    @BeforeEach
    void setup() {
        reservationRepository.deleteAll();

        Reservation reservation = new Reservation();
        reservation.setGuestName("Test User");
        reservation.setRoomType("DELUXE");
        reservation.setCheckInDate(LocalDate.of(2026, 5, 10));
        reservation.setCheckOutDate(LocalDate.of(2026, 5, 12));
        reservation.setContactNumber("0771234567");
        reservation.setTotalAmount(10000);
        reservation.setReservationNumber("ABC123");

        reservationRepository.save(reservation);
    }

    @Test
    void testRetrieveReservations() throws Exception {

        mockMvc.perform(get("/reservations")
                .with(user("testUser").roles("USER")))   
                .andExpect(status().isOk())
                .andExpect(view().name("reservations"))
                .andExpect(model().attributeExists("reservations"));
    }
}
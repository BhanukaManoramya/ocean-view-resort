package com.oceanview.resort.controller;

import com.oceanview.resort.entity.Reservation;
import com.oceanview.resort.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.oceanview.resort.entity.User;
import com.oceanview.resort.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.oceanview.resort.repository.ReservationRepository;
import java.time.temporal.ChronoUnit;

@Controller
public class WebController {
	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;
    private final ReservationService reservationService;
    private final ReservationRepository reservationRepository;

    public WebController(ReservationService reservationService,
            UserRepository userRepository,
            BCryptPasswordEncoder passwordEncoder,
            ReservationRepository reservationRepository) {
	this.reservationService = reservationService;
	this.userRepository = userRepository;
	this.passwordEncoder = passwordEncoder;
	this.reservationRepository = reservationRepository;
	}
    
    @GetMapping("/admin/add-user")
    public String showAddUserForm(Model model) {
        model.addAttribute("user", new User());
        return "add-user";
    }

    @PostMapping("/admin/add-user")
    public String addUser(@ModelAttribute User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return "redirect:/admin/add-user?success";
    }
    
    @GetMapping("/reservations")
    public String listReservations(Model model) {
        model.addAttribute("reservations", reservationRepository.findAll());
        return "reservations";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        return "add-reservation";
    }

    @PostMapping("/add")
    public String addReservation(@ModelAttribute Reservation reservation, Model model) {
        Reservation saved = reservationService.addReservation(reservation);
        model.addAttribute("reservation", saved);
        return "success";
    }
    @GetMapping("/bill/{number}")
    public String generateBill(@PathVariable String number, Model model) {

        Reservation reservation = reservationService.getReservation(number);

        long nights = ChronoUnit.DAYS.between(
                reservation.getCheckInDate(),
                reservation.getCheckOutDate());

        double rate = reservation.getTotalAmount() / nights;

        model.addAttribute("reservation", reservation);
        model.addAttribute("nights", nights);
        model.addAttribute("rate", rate);

        return "bill";
    }
    @GetMapping("/help")
    public String helpPage() {
        return "help";
    }
}
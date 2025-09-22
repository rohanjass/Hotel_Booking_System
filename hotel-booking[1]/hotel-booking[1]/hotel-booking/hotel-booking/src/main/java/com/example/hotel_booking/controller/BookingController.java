//package com.example.hotelbooking.controller;
//
//import com.example.hotelbooking.model.Booking;
//import com.example.hotelbooking.repository.BookingRepository;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@Controller
//public class BookingController {
//
//    private final BookingRepository bookingRepository;
//
//    public BookingController(BookingRepository bookingRepository) {
//        this.bookingRepository = bookingRepository;
//    }
//
//    // Show reservations
////    @GetMapping("/reservations")
////    public String reservations(Model model) {
////        List<Booking> bookings = bookingRepository.findAll();
////        model.addAttribute("bookings", bookings);
////        return "reservations";
////    }
//    @GetMapping("/reservations")
//    public String reservations(Model model) {
//        List<Booking> bookings = bookingRepository.findAll();
//        model.addAttribute("bookings", bookings);      // For the table (optional)
//        model.addAttribute("booking", new Booking());  // For the form
//        return "reservations";
//    }
//
//    // Save reservation
//    @PostMapping("/reserve")
//    public String saveBooking(@ModelAttribute Booking booking) {
//        booking.setStatus("Reserved");
//        bookingRepository.save(booking);
//        return "redirect:/reservations";
//    }
//
//    // Delete reservation
//    @GetMapping("/reservations/delete/{id}")
//    public String deleteBooking(@PathVariable Long id) {
//        bookingRepository.deleteById(id);
//        return "redirect:/reservations";
//    }
//}








//
//
//package com.example.hotelbooking.controller;
//
//import com.example.hotelbooking.model.Booking;
//import com.example.hotelbooking.repository.BookingRepository;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@Controller
//public class BookingController {
//
//    private final BookingRepository bookingRepository;
//
//    public BookingController(BookingRepository bookingRepository) {
//        this.bookingRepository = bookingRepository;
//    }
//
//    @GetMapping("/reservations")
//    public String reservations(Model model) {
//        List<Booking> bookings = bookingRepository.findAll();
//        model.addAttribute("bookings", bookings);
//        model.addAttribute("booking", new Booking());
//        return "reservations";
//    }
//
//    @PostMapping("/reserve")
//    public String saveBooking(@ModelAttribute Booking booking) {
//        booking.setStatus("Reserved");
//        bookingRepository.save(booking);
//        return "redirect:/reservations";
//    }
//
//    @GetMapping("/reservations/delete/{id}")
//    public String deleteBooking(@PathVariable Long id) {
//        bookingRepository.deleteById(id);
//        return "redirect:/reservations";
//    }
//}



package com.example.hotelbooking.controller;

import com.example.hotelbooking.model.Booking;
import com.example.hotelbooking.repository.BookingRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
        System.out.println("BookingController created successfully!");
    }

    @GetMapping("/reservations")
    public String reservations(Model model) {
        System.out.println("Accessing /reservations endpoint");
        try {
            List<Booking> bookings = bookingRepository.findAll();
            System.out.println("Found " + bookings.size() + " bookings");
            model.addAttribute("bookings", bookings);
            model.addAttribute("booking", new Booking());
            return "reservations";
        } catch (Exception e) {
            System.err.println("Error in reservations method: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @PostMapping("/reserve")
    public String saveBooking(@ModelAttribute Booking booking) {
        try {
            booking.setStatus("Reserved");
            bookingRepository.save(booking);
            System.out.println("Booking saved successfully: " + booking.getFullName());
            return "redirect:/reservations";
        } catch (Exception e) {
            System.err.println("Error saving booking: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/reservations?error=true";
        }
    }

    @GetMapping("/reservations/delete/{id}")
    public String deleteBooking(@PathVariable Long id) {
        try {
            bookingRepository.deleteById(id);
            System.out.println("Booking deleted: " + id);
            return "redirect:/reservations";
        } catch (Exception e) {
            System.err.println("Error deleting booking: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/reservations?error=true";
        }
    }
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "BookingController is working!";
    }
}
package com.salle_de_sport.controllers;


import com.salle_de_sport.entities.Booking;
import com.salle_de_sport.services.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/bookings")
public class BookingController {


    @Autowired
    private BookingService bookingService;


    @GetMapping
    public String listBookings(Model model) {
        model.addAttribute("bookings", bookingService.findAll());
        return "list-bookings";
    }


    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("booking", new Booking());
        return "add-booking";
    }


    @PostMapping("/save")
    public String saveBooking(@ModelAttribute("booking") Booking booking) {
        System.out.println("Received booking: " + booking);
        bookingService.save(booking);
        return "redirect:/bookings";
    }


//
//    @GetMapping("/edit/{id}")
//    public String showEditForm(@PathVariable Long id, Model model) {
//        model.addAttribute("booking", bookingService.findById(id));
//        return "edit-booking";
//    }


//    @PostMapping("/update/{id}")
//    public String updateBooking(@PathVariable Long id, @ModelAttribute Booking booking) {
//        bookingService.update(id, booking);
//        return "redirect:/bookings";
//    }


    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingService.deleteById(id);
        return "redirect:/bookings";    }
//
//    @GetMapping("/edit/{id}")
//    public String showEditForm(@PathVariable Long id, Model model) {
//        Booking booking = bookingService.findById(id);
//        model.addAttribute("booking", booking);
//        return "add-booking"; // reuse the form view for edit
//    }




    @GetMapping("/edit/{id}")
    public String showEditRoomForm(@PathVariable Long id, Model model) {
        model.addAttribute("booking", bookingService.findById(id));
        return "edit-booking";
    }


    @PostMapping("/update/{id}")
    public String updateBooking(@PathVariable Long id, @ModelAttribute Booking booking) {
        bookingService.update(id, booking);
        return "redirect:/bookings";
    }
}


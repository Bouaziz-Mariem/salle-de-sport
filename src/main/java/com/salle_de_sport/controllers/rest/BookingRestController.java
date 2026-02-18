package com.salle_de_sport.controllers.rest;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.salle_de_sport.entities.Booking;
import com.salle_de_sport.services.BookingService;




@RestController
@RequestMapping("/rest-bookings")
public class BookingRestController {


    @Autowired
    private BookingService bookingService;


    @PostMapping(value = "")
    // http://localhost:8088/rest-bookings
 /*
 {
  "user": "john.doe@example.com",
  "installation": "GYM",
  "reservationDate": "2025-06-10",
  "startTime": "10:00:00",
  "endTime": "11:00:00"
}
 */
    public ResponseEntity<Booking> create(@RequestBody Booking booking) {
        System.out.println("Reçu booking: " + booking);
        Booking createdBooking = bookingService.save(booking);
        return new ResponseEntity<>(createdBooking, HttpStatus.CREATED);
    }


    @GetMapping(value = "/{id}")
    // http://localhost:8088/rest-bookings/123
    public ResponseEntity<Booking> getById(@PathVariable("id") Long id) {
        Booking foundBooking = bookingService.findById(id);
        return new ResponseEntity<>(foundBooking, HttpStatus.OK);
    }


    @GetMapping(value = "/all")
    // http://localhost:8088/rest-bookings/all
    public ResponseEntity<List<Booking>> getAll() {
        List<Booking> foundBooking = bookingService.findAll();
        return new ResponseEntity<>(foundBooking, HttpStatus.OK);
    }


    @PutMapping(value = "/{id}")
    // http://localhost:8088/rest-bookings/123
 /*
 {
  "user": "jane.smith@example.com",
  "installation": "SWIMMING_POOL",
  "reservationDate": "2025-06-12",
  "startTime": "14:30:00",
  "endTime": "15:30:00"
}
 */
    public ResponseEntity<Booking> update(@PathVariable("id") Long id, @RequestBody Booking booking) {
        Booking updatedBooking = bookingService.update(id, booking);
        return new ResponseEntity<>(updatedBooking, HttpStatus.ACCEPTED);
    }


    @DeleteMapping(value = "/{id}")
    // http://localhost:8088/rest-bookings/123
    public ResponseEntity<Void> deleteById(@PathVariable("id") Long id) {
        bookingService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}

















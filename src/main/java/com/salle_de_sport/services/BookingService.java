package com.salle_de_sport.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.salle_de_sport.entities.Booking;
import com.salle_de_sport.repositories.BookingRepository;


@Service
@Transactional
public class BookingService {


    @Autowired
    private BookingRepository bookingRepository;// injection de dependances




    public Booking save(Booking booking) {
        return bookingRepository.save(booking);
    }


    public Booking findById(Long id) {
        return bookingRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("Unable to find reservation with id " + id));
    }


    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }


    public Booking update(Long id, Booking bookingUpdate) {
        Booking foundBooking = findById(id);
        foundBooking.setUser(bookingUpdate.getUser());
        foundBooking.setInstallation(bookingUpdate.getInstallation());
        foundBooking.setReservationDate(bookingUpdate.getReservationDate());
        foundBooking.setStartTime(bookingUpdate.getStartTime());
        foundBooking.setEndTime(bookingUpdate.getEndTime());
        return save(foundBooking);
    }


    public void deleteById(Long id) {
        bookingRepository.deleteById(id);
    }


    public void deleteAll() {
        bookingRepository.deleteAll();
    }
}

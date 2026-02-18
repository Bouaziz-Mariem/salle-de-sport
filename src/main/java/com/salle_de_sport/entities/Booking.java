package com.salle_de_sport.entities;

import com.salle_de_sport.enums.BookingType;

import jakarta.persistence.*;

import java.sql.Date;
import java.sql.Time;

import java.time.LocalDate;
import java.time.LocalDateTime;




//import lombok.Data;
//import lombok.NoArgsConstructor;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
@Entity
@Table(name = "bookings")
public class Booking {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "user", nullable = false)
    private String user;



    @Enumerated(EnumType.STRING)
    @Column(name = "installation", nullable = false)
   private BookingType installation ;



    @Column(name = "reservation_date")
    private LocalDate reservationDate;

    @Column(name = "start_time")
    private LocalDateTime startTime;

    @Column(name = "end_time")
    private LocalDateTime endTime;




    public Booking() {
    }


    public Booking(String user, BookingType installation, LocalDate reservationDate, LocalDateTime startTime, LocalDateTime endTime) {
        this.user = user;
        this.installation = installation;
        this.reservationDate = reservationDate;
        this.startTime= startTime;
        this.endTime = endTime;
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getUser() {
        return user;
    }


    public void setUser(String user) {
        this.user = user;
    }


   public BookingType getInstallation() {
        return installation;
    }


    public void setInstallation(BookingType installation) {
        this.installation = installation;
    }


    public LocalDate getReservationDate() {
        return reservationDate;
    }


    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }


    public LocalDateTime getStartTime() {
        return startTime;
    }


    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }


    public LocalDateTime getEndTime() {
        return endTime;
    }


    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", user='" + user + '\'' +
                ", reservationDate=" + reservationDate +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                '}';
    }
}



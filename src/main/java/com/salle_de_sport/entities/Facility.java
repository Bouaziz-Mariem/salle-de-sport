package com.salle_de_sport.entities;


import jakarta.persistence.*;


import java.util.List;


@Entity
@Table(name = "facilities")
public class Facility {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, length = 50)
    private String name;


    @Column(nullable = false, length = 50)
    private String type;


    @Column(nullable = false)
    private Integer capacity;



    @Column(name = "free-time", length = 20)
    private String freeTime;




    public Facility() {
    }


    public Facility(String name, String type, Integer capacity, String freeTime) {
        this.name = name;
        this.type = type;
        this.capacity = capacity;
        this.freeTime = freeTime;

    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getType() {
        return type;
    }


    public void setType(String type) {
        this.type = type;
    }


    public Integer getCapacity() {
        return capacity;
    }


    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }


    public String getFreeTime() {
        return freeTime;
    }


    public void setFreeTime(String freeTime) {
        this.freeTime = freeTime;
    }
}




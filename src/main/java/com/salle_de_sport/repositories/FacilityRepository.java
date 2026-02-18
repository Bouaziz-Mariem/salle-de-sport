package com.salle_de_sport.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.salle_de_sport.entities.Facility;


@Repository
public interface FacilityRepository extends JpaRepository<Facility, Long> {


}

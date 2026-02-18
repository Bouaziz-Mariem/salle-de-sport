package com.salle_de_sport.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.salle_de_sport.entities.User;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {


}
package com.kemalkeskin.task_pulse.repository;

import com.kemalkeskin.task_pulse.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    Optional<User>findByEmail(String email);
}

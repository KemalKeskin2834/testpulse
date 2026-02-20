package com.kemalkeskin.task_pulse.repository;

import com.kemalkeskin.task_pulse.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task,Integer> {

    List<Task>findByTaskEndDate(LocalDate taskEndDate);
}

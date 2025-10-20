package com.proyect.proyect_uno.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.proyect.proyect_uno.modelo.task;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository <task, Long> {

}

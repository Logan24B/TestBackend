package com.testbackend.pfinal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testbackend.pfinal.entities.Students;

public interface StudentsRepository extends JpaRepository<Students, Long> {
    // Additional query methods can be defined here if needed

}

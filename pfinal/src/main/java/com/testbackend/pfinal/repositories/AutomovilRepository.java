package com.testbackend.pfinal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.testbackend.pfinal.entities.AutomovilBD;

public interface AutomovilRepository extends JpaRepository<AutomovilBD, Long> 
{
    // Métodos personalizados si los necesitás
}

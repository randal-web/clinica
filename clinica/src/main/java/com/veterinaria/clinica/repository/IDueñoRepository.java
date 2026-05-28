package com.veterinaria.clinica.repository;

import com.veterinaria.clinica.model.Dueño;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDueñoRepository extends JpaRepository<Dueño, Long> {

}


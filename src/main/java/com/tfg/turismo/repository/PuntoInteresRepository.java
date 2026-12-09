package com.tfg.turismo.repository;

import com.tfg.turismo.model.PuntoInteres;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PuntoInteresRepository extends JpaRepository<PuntoInteres, Long> {
    List<PuntoInteres> findByCategoriaIgnoreCase(String categoria);
}
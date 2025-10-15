package com.firma.firma.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firma.firma.entities.FirmasExpiracion;

public interface FirmaExpiracionRepository extends JpaRepository<FirmasExpiracion, Long> {

    Optional<FirmasExpiracion> findByRut(Integer rut);

}

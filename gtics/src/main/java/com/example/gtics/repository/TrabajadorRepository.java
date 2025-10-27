package com.example.gtics.repository;

import com.example.gtics.entity.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrabajadorRepository extends JpaRepository<Trabajador, Integer> {

    List<Trabajador> findByNombre(String nombre);
    List<Trabajador> findByCargo(String cargo);

}
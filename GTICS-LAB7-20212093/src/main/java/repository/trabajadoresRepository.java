package repository;

import entity.trabajadores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface trabajadoresRepository extends JpaRepository<trabajadores, Integer> {
    List<trabajadores> findById(Integer id);
    List<trabajadores> findByNombre(String nombre);
    List<trabajadores> findByCargo(String cargo);

}
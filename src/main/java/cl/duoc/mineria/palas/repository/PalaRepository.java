package cl.duoc.mineria.palas.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.mineria.palas.model.Pala;

// Indica que esta interfaz maneja acceso a base de datos
@Repository
public interface PalaRepository extends JpaRepository<Pala, Long> {

    // Busca una pala por modelo
    Optional<Pala> findByModelo(String modelo);

    // Busca todas las palas según estado operativo
    List<Pala> findByEstadoOperativo(String estadoOperativo);

    // Busca todas las palas por sector
    List<Pala> findBySector(String sector);
}
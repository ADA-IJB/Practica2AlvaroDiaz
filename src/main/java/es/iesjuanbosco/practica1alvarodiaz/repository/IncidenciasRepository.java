package es.iesjuanbosco.practica1alvarodiaz.repository;

import es.iesjuanbosco.practica1alvarodiaz.entity.Incidencia;
import es.iesjuanbosco.practica1alvarodiaz.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidenciasRepository extends JpaRepository<Incidencia, Long> {
}

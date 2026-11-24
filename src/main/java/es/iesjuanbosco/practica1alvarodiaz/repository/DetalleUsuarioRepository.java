package es.iesjuanbosco.practica1alvarodiaz.repository;

import es.iesjuanbosco.practica1alvarodiaz.entity.DetalleUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleUsuarioRepository extends JpaRepository<DetalleUsuario, Long> {
}

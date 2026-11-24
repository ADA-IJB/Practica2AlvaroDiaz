package es.iesjuanbosco.practica1alvarodiaz.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Incidencia {
    public Incidencia(String mensajeIncidencia, Estados estado) {
        this.mensajeIncidencia = mensajeIncidencia;
        this.estado = estado;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensajeIncidencia;

    private Estados estado;

    @ManyToOne
    private Usuario usuario;
}

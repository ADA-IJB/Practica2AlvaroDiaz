package es.iesjuanbosco.practica1alvarodiaz.DTO;

import es.iesjuanbosco.practica1alvarodiaz.entity.Estados;
import es.iesjuanbosco.practica1alvarodiaz.entity.Usuario;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data   //Como no son entidades y no hay relaciones se puede usar @Data para generar los getters y setters
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IncidenciaResponse {
    private Long id;
    private String mensajeIncidencia;
    private Estados estado;
    private String emailUsuario;
}

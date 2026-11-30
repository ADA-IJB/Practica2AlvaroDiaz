package es.iesjuanbosco.practica1alvarodiaz.DTO;

import es.iesjuanbosco.practica1alvarodiaz.entity.Estados;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumeratedValue;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IncidenciaRequest {
    @NotEmpty(message = "El campo mensaje no puede estar vacío")
    private String mensajeIncidencia;
    @NotNull(message = "El campo estado no puede estar vacío")
    private Estados estado;
}

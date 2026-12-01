package es.iesjuanbosco.practica1alvarodiaz.service;

import es.iesjuanbosco.practica1alvarodiaz.DTO.IncidenciaRequest;
import es.iesjuanbosco.practica1alvarodiaz.DTO.IncidenciaResponse;
import es.iesjuanbosco.practica1alvarodiaz.DTO.UsuarioResponse;
import es.iesjuanbosco.practica1alvarodiaz.entity.Estados;
import es.iesjuanbosco.practica1alvarodiaz.entity.Incidencia;
import es.iesjuanbosco.practica1alvarodiaz.entity.Usuario;
import es.iesjuanbosco.practica1alvarodiaz.repository.IncidenciasRepository;
import io.micrometer.observation.ObservationFilter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IncidenciaService {
    private final IncidenciasRepository incidenciasRepository;

    public IncidenciaService(IncidenciasRepository incidenciasRepository) {
        this.incidenciasRepository = incidenciasRepository;
    }

    public List<IncidenciaResponse> findAll(String email, List<String> roles) {
        return incidenciasRepository.findAll().stream().filter(
                incidencia -> incidencia.getUsuario().getEmail().equals(email) || roles.contains("ROLE_ADMIN") || roles.contains("ROLE_TECNICO")
                )
                .map(incidencia -> IncidenciaResponse.builder()
                        .id(incidencia.getId())
                        .mensajeIncidencia(incidencia.getMensajeIncidencia())
                        .estado(incidencia.getEstado())
                        .emailUsuario(incidencia.getUsuario().getEmail())
                        .build())
                .toList();
    }

    public Optional<IncidenciaResponse> findById(Long id) {
        Optional<Incidencia> incidenciaOptional = incidenciasRepository.findById(id);
        if (incidenciaOptional.isEmpty()) {
            return Optional.empty();
        }
        Incidencia incidencia = incidenciaOptional.get();
        System.out.println(incidencia.getUsuario().getEmail());
        return Optional.of(
                IncidenciaResponse.builder()
                        .id(id)
                        .mensajeIncidencia(incidencia.getMensajeIncidencia())
                        .estado(incidencia.getEstado())
                        .emailUsuario(incidencia.getUsuario().getEmail())
                        .build()
        );
    }

    public IncidenciaResponse create(Incidencia incidencia) {
        incidencia.setId(null);
        incidenciasRepository.save(incidencia);
        return new IncidenciaResponse(
                incidencia.getId(),
                incidencia.getMensajeIncidencia(),
                incidencia.getEstado(),
                incidencia.getUsuario().getEmail()
        );
    }

    public Optional<IncidenciaResponse> update(Long id, IncidenciaRequest incidencia) {
        Incidencia incidencia_original = incidenciasRepository.findById(id).orElseGet(null);
        if (incidencia_original == null) {
            return Optional.empty();
        }
        incidencia_original.setId(id);
        incidencia_original.setMensajeIncidencia(incidencia.getMensajeIncidencia());
        incidencia_original.setEstado(incidencia.getEstado());
        incidenciasRepository.save(incidencia_original);
        return Optional.of(
                new IncidenciaResponse(
                        id,
                        incidencia.getMensajeIncidencia(),
                        incidencia.getEstado(),
                        incidencia_original.getUsuario().getEmail()
                )
        );
    }

    public boolean deleteById(Long id) {
        if (!incidenciasRepository.existsById(id)) {
            return false;
        }
        incidenciasRepository.deleteById(id);
        return true;
    }

    public boolean esPropietario(Long id, String email) {
        return incidenciasRepository.findById(id)
                .map(incidencia -> incidencia.getUsuario().getEmail().equals(email))
                .orElse(false);
    }

    public Optional<Incidencia> modifyEstado(Long id, Estados estado) {
        return incidenciasRepository.findById(id).map(incidencia -> {
            incidencia.setEstado(estado);
            return incidenciasRepository.save(incidencia);
        });
    }
}

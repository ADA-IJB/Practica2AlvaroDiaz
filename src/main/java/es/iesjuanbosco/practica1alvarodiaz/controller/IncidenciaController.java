package es.iesjuanbosco.practica1alvarodiaz.controller;

import es.iesjuanbosco.practica1alvarodiaz.DTO.IncidenciaRequest;
import es.iesjuanbosco.practica1alvarodiaz.DTO.IncidenciaResponse;
import es.iesjuanbosco.practica1alvarodiaz.entity.Estados;
import es.iesjuanbosco.practica1alvarodiaz.entity.Incidencia;
import es.iesjuanbosco.practica1alvarodiaz.entity.Usuario;
import es.iesjuanbosco.practica1alvarodiaz.service.IncidenciaService;
import es.iesjuanbosco.practica1alvarodiaz.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class IncidenciaController {
    private final IncidenciaService incidenciaService;
    private final UsuarioController usuarioController;

    public IncidenciaController(IncidenciaService incidenciaService, UsuarioController usuarioController) {
        this.incidenciaService = incidenciaService;
        this.usuarioController = usuarioController;
    }

    //GET http://localhost:8080/materias
    @GetMapping("/incidencias")
    public List<IncidenciaResponse> findAll(@AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getSubject();
        List<String> roles = jwt.getClaimAsStringList("roles");
        return incidenciaService.findAll(email, roles);
    }

    //GET http://localhost:8080/materias/5
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO') or @incidenciaService.esPropietario(#id, authentication.name)")
    @GetMapping("/incidencias/{id}")
    public ResponseEntity<IncidenciaResponse> findById(@PathVariable Long id) {
        return incidenciaService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    //POST http://localhost:8080/materias
    @PostMapping("/incidencias")
    public ResponseEntity<IncidenciaResponse> create(@Valid @RequestBody IncidenciaRequest incidencia, @AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getSubject();
        Usuario usuario = usuarioController.findUsuarioPorEmail(email);
        if (usuario == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(incidenciaService.create(new Incidencia(
                null,
                incidencia.getMensajeIncidencia(),
                incidencia.getEstado(),
                usuario
        )));
    }

    //PUT http://localhost:8080/materias/5
    @PutMapping("/incidencias/{id}")
    public ResponseEntity<IncidenciaResponse> update(@PathVariable Long id, @Valid @RequestBody IncidenciaRequest incidencia) {
        return incidenciaService.update(id, incidencia)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    //DELETE http://localhost:8080/materias/5
    @DeleteMapping("/incidencias/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        if (!incidenciaService.deleteById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @PatchMapping("/incidencias/{id}/estado")
    public ResponseEntity<Incidencia> modifyRoles(@PathVariable Long id, @RequestBody Estados estado) {
        return incidenciaService.modifyEstado(id, estado)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}

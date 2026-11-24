package es.iesjuanbosco.practica1alvarodiaz.controller;

import es.iesjuanbosco.practica1alvarodiaz.DTO.IncidenciaRequest;
import es.iesjuanbosco.practica1alvarodiaz.DTO.IncidenciaResponse;
import es.iesjuanbosco.practica1alvarodiaz.entity.Incidencia;
import es.iesjuanbosco.practica1alvarodiaz.entity.Usuario;
import es.iesjuanbosco.practica1alvarodiaz.service.IncidenciaService;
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

    public IncidenciaController(IncidenciaService usuarioService, UsuarioController usuarioController) {
        this.incidenciaService = usuarioService;
        this.usuarioController = usuarioController;
    }

    //GET http://localhost:8080/materias
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @GetMapping("/incidencias")
    public List<IncidenciaResponse> findAll() {
        return incidenciaService.findAll();
    }

    //GET http://localhost:8080/materias/5
    @GetMapping("/incidencias/{id}")
    public ResponseEntity<IncidenciaResponse> findById(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getSubject();
        Usuario usuario = usuarioController.findUsuarioPorEmail(email);

        Optional<IncidenciaResponse> incidencia = incidenciaService.findById(id);

        if (incidencia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        if (
                (usuario.getRoles().contains("ADMIN") || usuario.getRoles().contains("TECNICO"))
                || incidencia.get().getEmailUsuario().equals(email)
        ) {
            return incidencia
                    .map(ResponseEntity::ok).get();
        }
        return ResponseEntity.status(403).build();
    }

    //POST http://localhost:8080/materias
    @PostMapping("/incidencias")
    public ResponseEntity<IncidenciaResponse> create(@RequestBody IncidenciaRequest incidencia, @AuthenticationPrincipal Jwt jwt) {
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
    public ResponseEntity<IncidenciaResponse> update(@PathVariable Long id, @RequestBody IncidenciaRequest incidencia) {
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
}

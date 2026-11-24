package es.iesjuanbosco.practica1alvarodiaz.controller;

import es.iesjuanbosco.practica1alvarodiaz.entity.DetalleUsuario;
import es.iesjuanbosco.practica1alvarodiaz.entity.Usuario;
import es.iesjuanbosco.practica1alvarodiaz.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/{usuarioId}/detalle-usuario")
    public ResponseEntity<DetalleUsuario> createDetalleUsuario(
            @PathVariable String usuarioId,
            @RequestBody DetalleUsuario detalleUsuario) {
        return usuarioService.createDetalleUsuario(usuarioId, detalleUsuario)
                .map(detalle -> ResponseEntity.status(HttpStatus.CREATED).body(detalle))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{usuarioId}/detalle-usuario")
    public ResponseEntity<DetalleUsuario> findDetalleUsuario(@PathVariable String usuarioId) {
        return usuarioService.findDetalleUsuario(usuarioId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public Usuario findUsuarioPorEmail(@PathVariable String email) {
        return usuarioService.findUsuarioPorEmail(email).orElseGet(null);
    }

    @DeleteMapping("/{usuarioId}/detalle-usuario")
    public ResponseEntity<?> deleteDetalleUsuario(@PathVariable String usuarioId) {
        return usuarioService.deleteDetalleUsuario(usuarioId)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Usuario>> buscarUsuariosPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(usuarioService.buscarUsuariosPorNombre(nombre));
    }

    @GetMapping
    public ResponseEntity<?> getUsuarios() {
        return ResponseEntity.ok(usuarioService.getUsuarios());
    }

    @PatchMapping("/{email}/roles")
    public ResponseEntity<Usuario> modifyRoles(@PathVariable String email, @RequestBody String roles) {
        return usuarioService.modifyRoles(email, roles)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}

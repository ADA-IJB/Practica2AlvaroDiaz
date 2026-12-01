package es.iesjuanbosco.practica1alvarodiaz.controller;

import es.iesjuanbosco.practica1alvarodiaz.entity.Usuario;
import es.iesjuanbosco.practica1alvarodiaz.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    public Usuario findUsuarioPorEmail(@PathVariable String email) {
        return usuarioService.findUsuarioPorEmail(email).orElseGet(null);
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

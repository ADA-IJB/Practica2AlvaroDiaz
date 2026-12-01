package es.iesjuanbosco.practica1alvarodiaz.service;

import es.iesjuanbosco.practica1alvarodiaz.DTO.UsuarioResponse;
import es.iesjuanbosco.practica1alvarodiaz.entity.Usuario;
import es.iesjuanbosco.practica1alvarodiaz.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Optional<Usuario> findUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmailIgnoreCase(email);
    }

    public List<Usuario> buscarUsuariosPorNombre(String nombre) {
        return usuarioRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<UsuarioResponse> getUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(usuario -> UsuarioResponse.builder()
                        .email(usuario.getEmail())
                        .nombre(usuario.getNombre())
                        .apellidos(usuario.getApellidos())
                        .id(usuario.getId())
                        .build())
                .toList();
    }

    public Optional<Usuario> modifyRoles(String id, String roles) {
        return usuarioRepository.findByEmail(id).map(usuario -> {
            usuario.setRoles(roles);
            return usuarioRepository.save(usuario);
        });
    }
}

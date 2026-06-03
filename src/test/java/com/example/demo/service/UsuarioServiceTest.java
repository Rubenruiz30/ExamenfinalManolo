package com.example.demo.service;

import com.example.demo.model.Rol;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class UsuarioServiceTest {

    @Test
    void buscarUsuarioPorEmail() {
        UsuarioRepository repository = mock(UsuarioRepository.class);

        Usuario usuario = new Usuario();
        usuario.setNombre("Manolo");
        usuario.setEmail("test@test.com");
        usuario.setPassword("1234");
        usuario.setRol(Rol.USER);
        usuario.setActivo(true);

        when(repository.findByEmail("test@test.com")).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = repository.findByEmail("test@test.com");

        assertTrue(resultado.isPresent());
        assertEquals("Manolo", resultado.get().getNombre());
    }

    @Test
    void comprobarTokenAdmin() {
        UsuarioRepository repository = mock(UsuarioRepository.class);
        UsuarioService service = new UsuarioService(repository);

        assertTrue(service.esAdmin("1-ADMIN"));
        assertFalse(service.esAdmin("2-USER"));
    }

    @Test
    void loginConPasswordIncorrectaDaError() {
        UsuarioRepository repository = mock(UsuarioRepository.class);

        Usuario usuario = new Usuario();
        usuario.setEmail("test@test.com");
        usuario.setPassword("password_sin_cifrar");
        usuario.setRol(Rol.USER);
        usuario.setActivo(true);

        when(repository.findByEmail("test@test.com")).thenReturn(Optional.of(usuario));

        UsuarioService service = new UsuarioService(repository);

        assertThrows(RuntimeException.class, () -> {
            service.validarLogin("test@test.com", "1234");
        });
    }
}
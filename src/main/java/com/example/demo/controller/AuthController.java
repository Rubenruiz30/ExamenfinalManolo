package com.example.demo.controller;

import com.example.demo.model.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/register")
    public String registrar(@RequestBody Usuario usuario) {
        usuarioService.crearUsuario(usuario);
        return "Usuario registrado correctamente";
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario) {
        Usuario usuarioEncontrado = usuarioService.validarLogin(
                usuario.getEmail(),
                usuario.getPassword()
        );

        return "Login correcto. Usuario: " 
                + usuarioEncontrado.getNombre() 
                + " Rol: " 
                + usuarioEncontrado.getRol();
    }

    @PostMapping("/logout")
    public String logout() {
        return "Sesion cerrada correctamente";
    }
}
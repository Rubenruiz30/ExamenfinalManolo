package com.example.demo.dto;

public class LoginResponse {
    private String mensaje;
    private String token;
    private Long userId;
    private String nombre;
    private String rol;

    public LoginResponse(String mensaje, String token, Long userId, String nombre, String rol) {
        this.mensaje = mensaje;
        this.token = token;
        this.userId = userId;
        this.nombre = nombre;
        this.rol = rol;
    }

    public String getMensaje() { return mensaje; }
    public String getToken() { return token; }
    public Long getUserId() { return userId; }
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
}

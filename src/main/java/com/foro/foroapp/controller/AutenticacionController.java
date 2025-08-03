package com.foro.foroapp.controller;

import com.foro.foroapp.dto.DatosAutenticacionUsuario;
import com.foro.foroapp.dto.DatosJWTToken;
import com.foro.foroapp.model.Usuario;
import com.foro.foroapp.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity<DatosJWTToken> login(@RequestBody DatosAutenticacionUsuario datos) {
        var authToken = new UsernamePasswordAuthenticationToken(datos.correo(), datos.password());
        var authentication = authenticationManager.authenticate(authToken);
        var usuario = (Usuario) authentication.getPrincipal();
        var tokenJWT = tokenService.generarToken(usuario.getUsername());

        return ResponseEntity.ok(new DatosJWTToken(tokenJWT));
    }
}
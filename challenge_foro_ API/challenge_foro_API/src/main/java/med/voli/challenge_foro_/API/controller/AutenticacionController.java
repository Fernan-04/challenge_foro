package med.voli.challenge_foro_.API.controller;

import med.voli.challenge_foro_.API.domain.usuario.Usuario;
import med.voli.challenge_foro_.API.infra.security.DatosAutenticacion;
import med.voli.challenge_foro_.API.infra.security.DatosTokenJWT;
import med.voli.challenge_foro_.API.infra.security.TokenService;
import jakarta.validation.Valid;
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
    public ResponseEntity<DatosTokenJWT> autenticar(
            @RequestBody @Valid DatosAutenticacion datos) {

        var authToken = new UsernamePasswordAuthenticationToken(
                datos.login(), datos.clave());
        var autenticacion = authenticationManager.authenticate(authToken);
        var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());

        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }
}
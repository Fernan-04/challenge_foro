package med.voli.challenge_foro_.API.infra.security;

import jakarta.validation.constraints.NotBlank;

public record DatosAutenticacion(
        @NotBlank String login,
        @NotBlank String clave
) {}

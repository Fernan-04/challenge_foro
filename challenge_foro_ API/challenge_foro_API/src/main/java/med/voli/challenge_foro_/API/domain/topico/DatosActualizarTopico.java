package med.voli.challenge_foro_.API.domain.topico;

public record DatosActualizarTopico(
        String titulo,
        String mensaje,
        String curso,
        StatusTopico status
) {
}

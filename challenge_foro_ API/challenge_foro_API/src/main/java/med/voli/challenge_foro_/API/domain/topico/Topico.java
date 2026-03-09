package med.voli.challenge_foro_.API.domain.topico;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "topicos")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensaje;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Enumerated(EnumType.STRING)
    private StatusTopico status;

    private String autor;
    private String curso;
    private Boolean activo;

    public Topico(DatosRegistroTopico datos) {
        this.titulo        = datos.titulo();
        this.mensaje       = datos.mensaje();
        this.fechaCreacion = LocalDateTime.now();
        this.status        = StatusTopico.NO_RESPONDIDO;
        this.autor         = datos.autor();
        this.curso         = datos.curso();
        this.activo        = true;
    }

    public void actualizarDatos(DatosActualizarTopico datos) {
        if (datos.titulo()  != null && !datos.titulo().isBlank())
            this.titulo  = datos.titulo();
        if (datos.mensaje() != null && !datos.mensaje().isBlank())
            this.mensaje = datos.mensaje();
        if (datos.curso()   != null && !datos.curso().isBlank())
            this.curso   = datos.curso();
        if (datos.status()  != null)
            this.status  = datos.status();
    }

    public void desactivar() {
        this.activo = false;
    }
}

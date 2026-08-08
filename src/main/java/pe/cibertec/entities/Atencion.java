package pe.cibertec.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "atencion")
public class Atencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer numAtencion;
    private LocalDate fechaAtencion;

    @ManyToOne
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "cod_tipo")
    private Tipo tipo;

    //'A' = activo, 'I' = inactivo
    private String estado;

}

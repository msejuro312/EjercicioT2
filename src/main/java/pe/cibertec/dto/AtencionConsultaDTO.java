package pe.cibertec.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AtencionConsultaDTO {

    private Integer numAtencion;
    private LocalDate fechaAtencion;
    private String nomPaciente;
    private String nomTipoAtencion;
    private Double precio;

}

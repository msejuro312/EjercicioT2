package pe.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.cibertec.dto.AtencionConsultaDTO;
import pe.cibertec.entities.Atencion;

import java.time.LocalDate;
import java.util.List;

public interface AtencionRepository extends JpaRepository<Atencion, Integer> {

    @Query("SELECT new pe.cibertec.dto.AtencionConsultaDTO(a.numAtencion, a.fechaAtencion, p.nomPaciente, t.nomTipoAtencion, t.precio) " +
            "FROM Atencion a JOIN a.paciente p JOIN a.tipo t " +
            "WHERE a.fechaAtencion = :fecha")
    List<AtencionConsultaDTO> consultarPorFecha(@Param("fecha") LocalDate fecha);
}

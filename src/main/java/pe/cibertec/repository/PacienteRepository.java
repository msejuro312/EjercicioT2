package pe.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.cibertec.entities.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
}

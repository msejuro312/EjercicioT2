package pe.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.cibertec.entities.Tipo;

public interface TipoRepository extends JpaRepository<Tipo, Integer> {
}

package pe.cibertec.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pe.cibertec.dto.AtencionConsultaDTO;
import pe.cibertec.entities.Atencion;
import pe.cibertec.entities.Paciente;
import pe.cibertec.repository.AtencionRepository;
import pe.cibertec.repository.PacienteRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AtencionService {

    private final AtencionRepository atencionRepository;
    private final PacienteRepository pacienteRepository;

    public AtencionService(AtencionRepository atencionRepository, PacienteRepository pacienteRepository) {
        this.atencionRepository = atencionRepository;
        this.pacienteRepository = pacienteRepository;
    }

    public List<Atencion> listarAtenciones() {
        return atencionRepository.findAll();
    }

    public Optional<Atencion> obtenerAtencion(Integer numAtencion) {
        return atencionRepository.findById(numAtencion);
    }

    @Transactional
    public Atencion agregarAtencion(Atencion atencion) {
        Paciente paciente = atencion.getPaciente();
        if (paciente != null) {
            if (paciente.getIdPaciente() != null) {
                //validar si existe el paciente por su id
                Optional<Paciente> existente = pacienteRepository.findById(paciente.getIdPaciente());
                if (existente.isPresent()) {
                    paciente = existente.get();
                } else {
                    //en caso contrario, registrarlo (limpiar el id para que sea INSERT, no UPDATE)
                    paciente.setIdPaciente(null);
                    paciente = pacienteRepository.save(paciente);
                }
            } else {
                //paciente sin id: registrarlo
                paciente = pacienteRepository.save(paciente);
            }
            atencion.setPaciente(paciente);
        }
        //nueva atención se registra como activa
        atencion.setEstado("A");
        return atencionRepository.save(atencion);
    }

    @Transactional
    public Optional<Atencion> eliminarAtencion(Integer numAtencion) {
        return atencionRepository.findById(numAtencion)
                .map(atencion -> {
                    //borrado lógico: solo cambia el estado a 'I' (inactivo)
                    atencion.setEstado("I");
                    return atencionRepository.save(atencion);
                });
    }

    public List<AtencionConsultaDTO> consultarPorFecha(LocalDate fecha) {
        return atencionRepository.consultarPorFecha(fecha);
    }

}

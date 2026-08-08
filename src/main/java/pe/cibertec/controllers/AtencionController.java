package pe.cibertec.controllers;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.cibertec.dto.AtencionConsultaDTO;
import pe.cibertec.entities.Atencion;
import pe.cibertec.service.AtencionService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sejuro")
public class AtencionController {

    private final AtencionService atencionService;

    public AtencionController(AtencionService atencionService) {
        this.atencionService = atencionService;
    }

    @GetMapping
    public List<Atencion> listarAtenciones() {
        return atencionService.listarAtenciones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Atencion> obtenerAtencion(@PathVariable Integer id) {
        return atencionService.obtenerAtencion(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Atencion> agregarAtencion(@RequestBody Atencion atencion) {
        Atencion registrada = atencionService.agregarAtencion(atencion);
        return new ResponseEntity<>(registrada, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Atencion> eliminarAtencion(@PathVariable Integer id) {
        return atencionService.eliminarAtencion(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/consultar")
    public ResponseEntity<List<AtencionConsultaDTO>> consultarPorFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        List<AtencionConsultaDTO> resultados = atencionService.consultarPorFecha(fecha);
        if (resultados.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resultados);
    }

}

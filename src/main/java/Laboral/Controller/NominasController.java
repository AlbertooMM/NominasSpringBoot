package Laboral.Controller;

import Laboral.Modelo.EmpleadoModel;
import Laboral.Modelo.NominaModel;
import Laboral.Servicio.NominaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/nominas")
public class NominasController {

    private final NominaService nominaService;

    public NominasController(NominaService nominaService) {
        this.nominaService = nominaService;
    }

    @GetMapping("/empleados")
    public ResponseEntity<List<EmpleadoModel>> listarEmpleados() {
        return ResponseEntity.ok(nominaService.listarEmpleados());
    }

    @GetMapping("/{dni}")
    public ResponseEntity<?> consultarPorDni(@PathVariable String dni) {
        EmpleadoModel empleado = nominaService.buscarEmpleado(dni);
        if (empleado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "No existe ningún empleado con DNI " + dni));
        }
        NominaModel nomina = nominaService.consultarNomina(dni);
        return ResponseEntity.ok(Map.of(
                "empleado", empleado,
                "nomina", nomina
        ));
    }

    @PatchMapping("/{dni}")
    public ResponseEntity<?> modificarEmpleado(@PathVariable String dni,
                                               @RequestParam String campo,
                                               @RequestParam String valor) {
        try {
            nominaService.modificarEmpleado(dni, campo, valor);
            EmpleadoModel actualizado = nominaService.buscarEmpleado(dni);
            return ResponseEntity.ok(Map.of(
                    "mensaje", "Empleado actualizado correctamente.",
                    "empleado", actualizado
            ));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}
package Laboral.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    public record EstadoApi(String aplicacion, String estado, String[] endpoints) {
    }

    @GetMapping("/")
    public ResponseEntity<EstadoApi> inicio() {
        EstadoApi info = new EstadoApi(
                "API REST de Gestión de Nóminas",
                "activa",
                new String[]{
                        "GET /api/nominas/empleados",
                        "GET /api/nominas/{dni}",
                        "PATCH /api/nominas/{dni}"
                }
        );
        return ResponseEntity.ok(info);
    }
}
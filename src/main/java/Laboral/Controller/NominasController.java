package Laboral.Controller;

import Laboral.Modelo.EmpleadoModel;
import Laboral.Servicio.NominaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/nominas")
public class NominasController {
    private final NominaService nominaService;

    public NominasController(NominaService nominaService) {
        this.nominaService = nominaService;
    }

    @GetMapping
    public String listar(@RequestParam(value = "accion", defaultValue = "listar") String accion, Model model) {
        if (!"listar".equals(accion)) return "redirect:/nominas?accion=listar";
        model.addAttribute("empleados", nominaService.listarEmpleados());
        return "empleados";
    }

    @PostMapping(params = "accion=consultarSalario")
    public String consultar(@RequestParam("dni") String dni, Model model) {
        EmpleadoModel empleado = nominaService.buscarEmpleado(dni);
        model.addAttribute("empleado", empleado);
        model.addAttribute("nomina", empleado == null ? null : nominaService.consultarNomina(dni));
        return "resultado";
    }

    @PostMapping(params = "accion=modificar")
    public String modificar(@RequestParam String dni, @RequestParam String campo,
                            @RequestParam String valor, RedirectAttributes redirectAttributes) {
        try {
            nominaService.modificarEmpleado(dni, campo, valor);
            redirectAttributes.addFlashAttribute("mensaje", "Empleado actualizado correctamente.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/nominas?accion=listar";
    }
}

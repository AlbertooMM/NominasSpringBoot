package Laboral.Servicio;

import Laboral.BBDD.DAO.EmpleadoDao;
import Laboral.BBDD.DAO.NominasDao;
import Laboral.Modelo.EmpleadoModel;
import Laboral.Modelo.NominaModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class NominaService {
    private final EmpleadoDao empleadoDao;
    private final NominasDao nominasDao;
    private final Nomina calculadora = new Nomina();

    public NominaService(EmpleadoDao empleadoDao, NominasDao nominasDao) {
        this.empleadoDao = empleadoDao;
        this.nominasDao = nominasDao;
    }

    public List<EmpleadoModel> listarEmpleados() { return empleadoDao.obtenerTodos(); }

    public EmpleadoModel buscarEmpleado(String dni) { return empleadoDao.buscarPorDni(dni); }

    public NominaModel consultarNomina(String dni) {
        return nominasDao.buscarPorDni(dni);
    }

    @Transactional
    public void modificarEmpleado(String dni, String campo, String valor) {
        EmpleadoModel empleado = empleadoDao.buscarPorDni(dni);
        if (empleado == null) return;
        switch (campo) {
            case "nombre": empleado.setNombre(valor); break;
            case "sexo":
                if (valor == null || valor.length() != 1) throw new IllegalArgumentException("El sexo debe ser un carácter.");
                empleado.setSexo(valor.charAt(0)); break;
            case "categoria":
                int categoria = Integer.parseInt(valor);
                if (categoria < 1 || categoria > 10) throw new IllegalArgumentException("La categoría debe estar entre 1 y 10.");
                empleado.setCategoria(categoria); break;
            case "anyos":
                int anyos = Integer.parseInt(valor);
                if (anyos < 0) throw new IllegalArgumentException("Los años trabajados no pueden ser negativos.");
                empleado.setAnyos(anyos); break;
            default: throw new IllegalArgumentException("Campo no válido: " + campo);
        }
        empleadoDao.actualizar(empleado);
        nominasDao.actualizarSueldo(dni, calculadora.sueldo(empleado));
    }
}

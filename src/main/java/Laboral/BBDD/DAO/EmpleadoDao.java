package Laboral.BBDD.DAO;

import Laboral.Modelo.EmpleadoModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmpleadoDao {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<EmpleadoModel> mapper = (rs, rowNum) -> new EmpleadoModel(
            rs.getString("nombre"), rs.getString("dni"),
            rs.getString("sexo").charAt(0), rs.getInt("categoria"), rs.getInt("anyos"));

    public EmpleadoDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<EmpleadoModel> obtenerTodos() {
        return jdbcTemplate.query("SELECT nombre, dni, sexo, categoria, anyos FROM empleados", mapper);
    }

    public EmpleadoModel buscarPorDni(String dni) {
        List<EmpleadoModel> empleados = jdbcTemplate.query(
                "SELECT nombre, dni, sexo, categoria, anyos FROM empleados WHERE dni = ?", mapper, dni);
        return empleados.isEmpty() ? null : empleados.get(0);
    }

    public boolean actualizar(EmpleadoModel empleado) {
        return jdbcTemplate.update("UPDATE empleados SET nombre = ?, sexo = ?, categoria = ?, anyos = ? WHERE dni = ?",
                empleado.getNombre(), String.valueOf(empleado.getSexo()), empleado.getCategoria(),
                empleado.getAnyos(), empleado.getDni()) > 0;
    }
}

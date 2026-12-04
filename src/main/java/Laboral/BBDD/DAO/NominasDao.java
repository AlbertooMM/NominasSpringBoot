package Laboral.BBDD.DAO;

import Laboral.Modelo.NominaModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class NominasDao {
    private final JdbcTemplate jdbcTemplate;

    public NominasDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public NominaModel buscarPorDni(String dni) {
        List<NominaModel> nominas = jdbcTemplate.query(
                "SELECT dni, sueldo FROM nominas WHERE dni = ?",
                (rs, rowNum) -> new NominaModel(rs.getString("dni"), rs.getInt("sueldo")), dni);
        return nominas.isEmpty() ? null : nominas.get(0);
    }

    public boolean actualizarSueldo(String dni, int sueldo) {
        return jdbcTemplate.update("UPDATE nominas SET sueldo = ? WHERE dni = ?", sueldo, dni) > 0;
    }
}

package co.edu.poli.examen2_Moreno.servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import co.edu.poli.examen2_Moreno.modelo.Asegurado;

public class DAOAsegurado implements CRUD<Asegurado> {

    @Override
    public String create(Asegurado a) throws Exception {

        Connection con = ConexionBD.getInstancia().getConexion();

        String SQL_INSERT = "INSERT INTO asegurado (id_asegurado, nombre) VALUES (?, ?)";

        PreparedStatement ps = con.prepareStatement(SQL_INSERT);
        ps.setString(1, a.getId_Asegurado());
        ps.setString(2, a.getNombre());

        try {
            ps.executeUpdate();
            return "Asegurado [" + a.getId_Asegurado() + "] creado correctamente.";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    @Override
    public <K> Asegurado readone(K id) throws Exception {

        Connection con = ConexionBD.getInstancia().getConexion();

        String SQL_SELECT = "SELECT id_asegurado, nombre FROM asegurado WHERE id_asegurado = ?";

        PreparedStatement ps = con.prepareStatement(SQL_SELECT);
        ps.setString(1, (String) id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Asegurado(
                rs.getString("id_asegurado"),
                rs.getString("nombre")
            );
        }

        return null;
    }

    @Override
    public List<Asegurado> readall() throws Exception {

        Connection con = ConexionBD.getInstancia().getConexion();
        List<Asegurado> lista = new ArrayList<>();

        String SQL_SELECT = "SELECT id_asegurado, nombre FROM asegurado";

        PreparedStatement ps = con.prepareStatement(SQL_SELECT);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Asegurado a = new Asegurado(
                rs.getString("id_asegurado"),
                rs.getString("nombre")
            );
            lista.add(a);
        }

        return lista;
    }
}

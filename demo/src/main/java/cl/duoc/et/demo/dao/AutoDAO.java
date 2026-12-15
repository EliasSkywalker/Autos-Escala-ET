package cl.duoc.et.demo.dao;

import Model.AutoBasico;
import Model.AutoColeccionable;
import Model.AutoEscala;
import cl.duoc.et.demo.config.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AutoDAO {

    public boolean guardar(AutoEscala auto) {
        String sql = "INSERT INTO autos_escala " +
                "(codigo, tipo_auto, marca, modelo, anio, escala, precio_base, estado, serie, acabado, edicion, numero_serie) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String tipoAuto = (auto instanceof AutoColeccionable) ? "COLECCIONABLE" : "BASICO";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, auto.getCodigo());
            ps.setString(2, tipoAuto);
            ps.setString(3, auto.getMarca());
            ps.setString(4, auto.getModelo());
            ps.setInt(5, auto.getAnio());
            ps.setString(6, auto.getEscala());
            ps.setDouble(7, auto.getPrecioBase());
            ps.setString(8, auto.getEstado());

            if (auto instanceof AutoBasico basico) {
                ps.setString(9, basico.getSerie());
                ps.setString(10, basico.getAcabado());
                ps.setNull(11, java.sql.Types.VARCHAR);
                ps.setNull(12, java.sql.Types.INTEGER);
            } else if (auto instanceof AutoColeccionable coleccionable) {
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setNull(10, java.sql.Types.VARCHAR);
                ps.setString(11, coleccionable.getEdicion());
                ps.setInt(12, coleccionable.getNumeroSerie());
            } else {
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setNull(10, java.sql.Types.VARCHAR);
                ps.setNull(11, java.sql.Types.VARCHAR);
                ps.setNull(12, java.sql.Types.INTEGER);
            }

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public AutoEscala buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM autos_escala WHERE codigo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearAuto(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<AutoEscala> listarTodos() {
        List<AutoEscala> lista = new ArrayList<>();
        String sql = "SELECT * FROM autos_escala";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearAuto(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizar(AutoEscala auto) {
        String sql = "UPDATE autos_escala SET marca = ?, modelo = ?, anio = ?, escala = ?, precio_base = ?, estado = ? WHERE codigo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, auto.getMarca());
            ps.setString(2, auto.getModelo());
            ps.setInt(3, auto.getAnio());
            ps.setString(4, auto.getEscala());
            ps.setDouble(5, auto.getPrecioBase());
            ps.setString(6, auto.getEstado());
            ps.setString(7, auto.getCodigo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM autos_escala WHERE codigo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private AutoEscala mapearAuto(ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo");
        String tipo = rs.getString("tipo_auto");
        String marca = rs.getString("marca");
        String modelo = rs.getString("modelo");
        int anio = rs.getInt("anio");
        String escala = rs.getString("escala");
        double precioBase = rs.getDouble("precio_base");

        if ("COLECCIONABLE".equalsIgnoreCase(tipo)) {
            String edicion = rs.getString("edicion");
            int numeroSerie = rs.getInt("numero_serie");
            return new AutoColeccionable(codigo, marca, modelo, anio, escala, precioBase, edicion, numeroSerie);
        } else {
            String serie = rs.getString("serie");
            String acabado = rs.getString("acabado");
            return new AutoBasico(codigo, marca, modelo, anio, escala, precioBase, serie, acabado);
        }
    }
}
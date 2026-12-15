package cl.duoc.et.demo.dao;

import Model.Coleccionista;
import cl.duoc.et.demo.config.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ColeccionistaDAO {

    public boolean guardar(Coleccionista coleccionista) {
        String sql = "INSERT INTO coleccionistas (nombre, correo, telefono) VALUES (?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, coleccionista.getNombre());
            ps.setString(2, coleccionista.getCorreo());
            ps.setInt(3, coleccionista.getTelefono());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Coleccionista buscarPorId(int id) {
        String sql = "SELECT id, nombre, correo, telefono FROM coleccionistas WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Coleccionista(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            rs.getInt("telefono")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Coleccionista> listarTodos() {
        List<Coleccionista> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, correo, telefono FROM coleccionistas";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Coleccionista(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getInt("telefono")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizar(Coleccionista coleccionista) {
        String sql = "UPDATE coleccionistas SET nombre = ?, correo = ?, telefono = ? WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, coleccionista.getNombre());
            ps.setString(2, coleccionista.getCorreo());
            ps.setInt(3, coleccionista.getTelefono());
            ps.setInt(4, coleccionista.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM coleccionistas WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
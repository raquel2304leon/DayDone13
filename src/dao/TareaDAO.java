package dao;

import conexion.ConexionBD;
import modelo.Tarea;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TareaDAO {

    // ── 1. INSERTAR ──────────────────────────────────────────
    public boolean insertarTarea(Tarea tarea) {
        String sql = "INSERT INTO tareas (titulo, descripcion, fecha, prioridad, estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tarea.getTitulo());
            ps.setString(2, tarea.getDescripcion());
            ps.setString(3, tarea.getFecha());
            ps.setString(4, tarea.getPrioridad());
            ps.setString(5, tarea.getEstado());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }

    // ── 2. LISTAR ────────────────────────────────────────────
    // Consulta todos los registros de la tabla y los devuelve en una lista
    public List<Tarea> listarTareas() {
        List<Tarea> lista = new ArrayList<>();
        String sql = "SELECT * FROM tareas";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // rs.next() avanza una fila a la vez hasta que no haya mas
            while (rs.next()) {
                Tarea t = new Tarea(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("descripcion"),
                    rs.getString("fecha"),
                    rs.getString("prioridad"),
                    rs.getString("estado")
                );
                lista.add(t);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    // ── 3. ACTUALIZAR ────────────────────────────────────────
    // Busca la tarea por ID y reemplaza todos sus datos
    public boolean actualizarTarea(Tarea tarea) {
        String sql = "UPDATE tareas SET titulo=?, descripcion=?, fecha=?, prioridad=?, estado=? WHERE id=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tarea.getTitulo());
            ps.setString(2, tarea.getDescripcion());
            ps.setString(3, tarea.getFecha());
            ps.setString(4, tarea.getPrioridad());
            ps.setString(5, tarea.getEstado());
            ps.setInt(6, tarea.getId()); // el WHERE id=?
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    // ── 4. ELIMINAR ──────────────────────────────────────────
    // Borra el registro que tenga ese ID
    public boolean eliminarTarea(int id) {
        String sql = "DELETE FROM tareas WHERE id=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }
}
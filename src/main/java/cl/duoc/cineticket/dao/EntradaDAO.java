package cl.duoc.cineticket.dao;
import cl.duoc.cineticket.model.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class EntradaDAO {
    public void registrarEntrada(Entrada entrada) {
        String sql = "INSERT INTO entradas (codigo, tipo, pelicula, fecha, horario, numero_asiento, estado, precio, cliente_rut, sector, fila, tipo_proyeccion, lentes_incluidos, categoria_asiento, beneficio_incluido) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, entrada.getCodigo());
            stmt.setString(2, entrada.getTipo());
            stmt.setString(3, entrada.getPelicula());
            stmt.setDate(4, java.sql.Date.valueOf(entrada.getFecha()));
            stmt.setString(5, entrada.getHorario());
            stmt.setString(6, entrada.getNumeroAsiento());
            stmt.setString(7, entrada.getEstado());
            stmt.setDouble(8, entrada.getPrecio());
            stmt.setString(9, entrada.getCliente().getRut());
            stmt.setString(10, entrada.getSector());
            stmt.setString(11, entrada.getFila());
            stmt.setString(12, entrada.getTipoProyeccion());
            stmt.setBoolean(13, entrada.isLentesIncluidos());
            stmt.setString(14, entrada.getCategoriaAsiento());
            stmt.setString(15, entrada.getBeneficioIncluido());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar entrada: " + e.getMessage());
        }
    }
    public Entrada buscarEntrada(String codigo) {
        String sql = "SELECT * FROM entradas WHERE codigo = ?";
        try (Connection conn = ConexionDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                ClienteDAO clienteDAO = new ClienteDAO();
                Cliente cliente = clienteDAO.buscarCliente(rs.getString("cliente_rut"));
                String tipo = rs.getString("tipo");
                Entrada entrada = null;
                if (tipo.equals("NORMAL")) {
                    entrada = new EntradaNormal(
                            rs.getString("codigo"),
                            rs.getString("pelicula"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("horario"),
                            rs.getString("numero_asiento"),
                            rs.getString("estado"),
                            rs.getDouble("precio"),
                            rs.getString("sector"),
                            rs.getString("fila"),
                            cliente
                    );
                } else if (tipo.equals("3D")) {
                    entrada = new Entrada3D(
                            rs.getString("codigo"),
                            rs.getString("pelicula"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("horario"),
                            rs.getString("numero_asiento"),
                            rs.getString("estado"),
                            rs.getDouble("precio"),
                            rs.getString("tipo_proyeccion"),
                            rs.getBoolean("lentes_incluidos"),
                            cliente
                    );
                } else if (tipo.equals("VIP")) {
                    entrada = new EntradaVIP(
                            rs.getString("codigo"),
                            rs.getString("pelicula"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("horario"),
                            rs.getString("numero_asiento"),
                            rs.getString("estado"),
                            rs.getDouble("precio"),
                            rs.getString("categoria_asiento"),
                            rs.getString("beneficio_incluido"),
                            cliente
                    );
                }
                return entrada;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar entrada: " + e.getMessage());
        }
        return null;
    }
    public List<Entrada> listarEntradas() {
        List<Entrada> entradas = new ArrayList<>();
        String sql = "SELECT codigo FROM entradas";
        try (Connection conn = ConexionDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Entrada entrada = buscarEntrada(rs.getString("codigo"));
                if (entrada != null) {
                    entradas.add(entrada);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar entradas: " + e.getMessage());
        }
        return entradas;
    }
    public void eliminarEntrada(String codigo) {
        String sql = "DELETE FROM entradas WHERE codigo = ?";
        try (Connection conn = ConexionDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar entrada: " + e.getMessage());
        }
    }
    public void actualizarEntrada(Entrada entrada) {
        String sql = "UPDATE entradas SET pelicula = ?, fecha = ?, horario = ?, numero_asiento = ?, estado = ?, precio = ?, cliente_rut = ?, sector = ?, fila = ?, tipo_proyeccion = ?, lentes_incluidos = ?, categoria_asiento = ?, beneficio_incluido = ? WHERE codigo = ?";
        try (Connection conn = ConexionDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, entrada.getPelicula());
            stmt.setDate(2, java.sql.Date.valueOf(entrada.getFecha()));
            stmt.setString(3, entrada.getHorario());
            stmt.setString(4, entrada.getNumeroAsiento());
            stmt.setString(5, entrada.getEstado());
            stmt.setDouble(6, entrada.getPrecio());
            stmt.setString(7, entrada.getCliente().getRut());
            stmt.setString(8, entrada.getSector());
            stmt.setString(9, entrada.getFila());
            stmt.setString(10, entrada.getTipoProyeccion());
            stmt.setBoolean(11, entrada.isLentesIncluidos());
            stmt.setString(12, entrada.getCategoriaAsiento());
            stmt.setString(13, entrada.getBeneficioIncluido());
            stmt.setString(14, entrada.getCodigo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar entrada: " + e.getMessage());
        }
    }
    public List<Entrada> buscarEntradas(String texto) {
        List<Entrada> entradas = new ArrayList<>();
        String sql = "SELECT e.codigo FROM entradas e " +
                "INNER JOIN clientes c ON e.cliente_rut = c.rut " +
                "WHERE e.codigo LIKE ? OR c.nombre LIKE ? " +
                "OR c.rut LIKE ? OR c.correo LIKE ?";
        try (Connection conn = ConexionDAO.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + texto + "%");
            stmt.setString(2, "%" + texto + "%");
            stmt.setString(3, "%" + texto + "%");
            stmt.setString(4, "%" + texto + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Entrada entrada = buscarEntrada(rs.getString("codigo"));
                if (entrada != null) {
                    entradas.add(entrada);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar entradas: " + e.getMessage());
        }
        return entradas;
    }
}
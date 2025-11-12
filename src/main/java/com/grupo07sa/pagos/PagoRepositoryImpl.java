package com.grupo07sa.pagos;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PagoRepositoryImpl implements PagoRepository {

    private ClientDB db;

    public PagoRepositoryImpl() { this.db = new ClientDB(); }

    @Override
    public List<PagoDTO> getAllPagos() {
        Connection conn = null;
        List<PagoDTO> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM pagos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                PagoDTO p = new PagoDTO();
                p.setId(rs.getString("id"));
                p.setFecha(rs.getString("fecha"));
                p.setHora(rs.getString("hora"));
                p.setMonto(rs.getString("monto"));
                p.setTipoPago(rs.getString("tipo_pago"));
                p.setPedidoId(rs.getString("pedido_id"));
                lista.add(p);
            }
        } catch (SQLException ex) {
            throw new MyException("Error al obtener pagos: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return lista;
    }

    @Override
    public PagoDTO findPago(String id) {
        Connection conn = null;
        PagoDTO p = null;
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM pagos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                p = new PagoDTO();
                p.setId(rs.getString("id"));
                p.setFecha(rs.getString("fecha"));
                p.setHora(rs.getString("hora"));
                p.setMonto(rs.getString("monto"));
                p.setTipoPago(rs.getString("tipo_pago"));
                p.setPedidoId(rs.getString("pedido_id"));
            } else throw new MyException("Pago no encontrado con ID: " + id, 0);
        } catch (SQLException ex) {
            throw new MyException("Error al buscar pago: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return p;
    }

    @Override
    public PagoDTO createPago(String fecha, String hora, String monto, String tipo_pago, String pedido_id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO pagos(fecha, hora, monto, tipo_pago, pedido_id) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, fecha);
            stmt.setString(2, hora);
            stmt.setDouble(3, Double.parseDouble(monto));
            stmt.setString(4, tipo_pago);
            stmt.setLong(5, Long.parseLong(pedido_id));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("No se pudo crear pago", 0);

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return findPago(rs.getString(1));
            else throw new MyException("No se pudo obtener ID del pago", 0);
        } catch (SQLException ex) {
            throw new MyException("Error al crear pago: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public PagoDTO updatePago(PagoDTO pago) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "UPDATE pagos SET fecha = ?, hora = ?, monto = ?, tipo_pago = ?, pedido_id = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, pago.getFecha());
            stmt.setString(2, pago.getHora());
            stmt.setDouble(3, Double.parseDouble(pago.getMonto()));
            stmt.setString(4, pago.getTipoPago());
            stmt.setLong(5, Long.parseLong(pago.getPedidoId()));
            stmt.setInt(6, Integer.parseInt(pago.getId()));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("Pago no encontrado con ID: " + pago.getId(), 0);
            return findPago(pago.getId());
        } catch (SQLException ex) {
            throw new MyException("Error al actualizar pago: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public boolean deletePagoById(String id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM pagos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new MyException("Error al eliminar pago: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public List<String[]> getAtrPagos(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM pagos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] fila = new String[atributos.length];
                for (int i = 0; i < atributos.length; i++) fila[i] = rs.getString(atributos[i]);
                lista.add(fila);
            }
        } catch (SQLException ex) { System.err.println("Error al obtener atributos pagos: " + ex.getMessage()); }
        finally { if (conn != null) db.cerrarConexion(); }
        return lista;
    }
}


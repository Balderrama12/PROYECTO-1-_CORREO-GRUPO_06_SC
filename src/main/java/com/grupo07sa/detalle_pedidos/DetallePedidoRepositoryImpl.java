package com.grupo07sa.detalle_pedidos;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetallePedidoRepositoryImpl implements DetallePedidoRepository {

    private ClientDB db;

    public DetallePedidoRepositoryImpl() { this.db = new ClientDB(); }

    @Override
    public List<DetallePedidoDTO> getAllDetallePedidos() {
        Connection conn = null;
        List<DetallePedidoDTO> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM detalle_pedidos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                DetallePedidoDTO d = new DetallePedidoDTO();
                d.setId(rs.getString("id"));
                d.setCantidad(rs.getString("cantidad"));
                d.setSubtotal(rs.getString("subtotal"));
                d.setPedidoId(rs.getString("pedido_id"));
                d.setProductoId(rs.getString("producto_id"));
                lista.add(d);
            }
        } catch (SQLException e) {
            throw new MyException("Error al obtener detalle pedidos: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return lista;
    }

    @Override
    public DetallePedidoDTO findDetallePedido(String id) {
        Connection conn = null;
        DetallePedidoDTO d = null;
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM detalle_pedidos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                d = new DetallePedidoDTO();
                d.setId(rs.getString("id"));
                d.setCantidad(rs.getString("cantidad"));
                d.setSubtotal(rs.getString("subtotal"));
                d.setPedidoId(rs.getString("pedido_id"));
                d.setProductoId(rs.getString("producto_id"));
            } else throw new MyException("Detalle pedido no encontrado con ID: " + id, 0);
        } catch (SQLException e) {
            throw new MyException("Error al buscar detalle pedido: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return d;
    }

    @Override
    public DetallePedidoDTO createDetallePedido(int cantidad, double subtotal, String pedido_id, String producto_id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO detalle_pedidos(cantidad, subtotal, pedido_id, producto_id) VALUES(?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, cantidad);
            stmt.setDouble(2, subtotal);
            stmt.setLong(3, Long.parseLong(pedido_id));
            stmt.setLong(4, Long.parseLong(producto_id));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("No se pudo crear detalle pedido", 0);
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return findDetallePedido(rs.getString(1));
            else throw new MyException("No se pudo obtener ID del detalle pedido", 0);
        } catch (SQLException e) {
            throw new MyException("Error al crear detalle pedido: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public DetallePedidoDTO updateDetallePedido(DetallePedidoDTO detalle) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "UPDATE detalle_pedidos SET cantidad = ?, subtotal = ?, pedido_id = ?, producto_id = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(detalle.getCantidad()));
            stmt.setDouble(2, Double.parseDouble(detalle.getSubtotal()));
            stmt.setLong(3, Long.parseLong(detalle.getPedidoId()));
            stmt.setLong(4, Long.parseLong(detalle.getProductoId()));
            stmt.setInt(5, Integer.parseInt(detalle.getId()));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("Detalle pedido no encontrado con ID: " + detalle.getId(), 0);
            return findDetallePedido(detalle.getId());
        } catch (SQLException e) {
            throw new MyException("Error al actualizar detalle pedido: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public boolean deleteDetallePedidoById(String id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM detalle_pedidos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new MyException("Error al eliminar detalle pedido: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public List<String[]> getAtrDetallePedidos(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM detalle_pedidos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] fila = new String[atributos.length];
                for (int i = 0; i < atributos.length; i++) fila[i] = rs.getString(atributos[i]);
                lista.add(fila);
            }
        } catch (SQLException e) { System.err.println("Error al obtener atributos de detalle pedidos: " + e.getMessage()); }
        finally { if (conn != null) db.cerrarConexion(); }
        return lista;
    }
}


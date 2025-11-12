package com.grupo07sa.pedidos;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoRepositoryImpl implements PedidoRepository {

    private ClientDB db;

    public PedidoRepositoryImpl() {
        this.db = new ClientDB();
    }

    @Override
    public List<PedidoDTO> getAllPedidos() {
        Connection conn = null;
        List<PedidoDTO> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM pedidos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                PedidoDTO p = new PedidoDTO();
                p.setId(rs.getString("id"));
                p.setFecha(rs.getString("fecha"));
                p.setHora(rs.getString("hora"));
                p.setTotal(rs.getString("total"));
                p.setUserId(rs.getString("user_id"));
                p.setTiendaId(rs.getString("tienda_id"));
                lista.add(p);
            }
        } catch (SQLException e) {
            throw new MyException("Error al obtener pedidos: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return lista;
    }

    @Override
    public PedidoDTO findPedido(String id) {
        Connection conn = null;
        PedidoDTO p = null;
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM pedidos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                p = new PedidoDTO();
                p.setId(rs.getString("id"));
                p.setFecha(rs.getString("fecha"));
                p.setHora(rs.getString("hora"));
                p.setTotal(rs.getString("total"));
                p.setUserId(rs.getString("user_id"));
                p.setTiendaId(rs.getString("tienda_id"));
            } else throw new MyException("Pedido no encontrado con ID: " + id, 0);
        } catch (SQLException e) {
            throw new MyException("Error al buscar el pedido: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return p;
    }

    @Override
    public PedidoDTO createPedido(String fecha, String hora, double total, String user_id, String tienda_id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO pedidos(fecha, hora, total, user_id, tienda_id) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, fecha);
            stmt.setString(2, hora);
            stmt.setDouble(3, total);
            stmt.setLong(4, Long.parseLong(user_id));
            stmt.setLong(5, Long.parseLong(tienda_id));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("No se pudo crear el pedido", 0);

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return findPedido(rs.getString(1));
            else throw new MyException("No se pudo obtener el ID del pedido", 0);
        } catch (SQLException e) {
            throw new MyException("Error al crear el pedido: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public PedidoDTO updatePedido(PedidoDTO pedido) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "UPDATE pedidos SET fecha = ?, hora = ?, total = ?, user_id = ?, tienda_id = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, pedido.getFecha());
            stmt.setString(2, pedido.getHora());
            stmt.setDouble(3, Double.parseDouble(pedido.getTotal()));
            stmt.setLong(4, Long.parseLong(pedido.getUserId()));
            stmt.setLong(5, Long.parseLong(pedido.getTiendaId()));
            stmt.setInt(6, Integer.parseInt(pedido.getId()));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("Pedido no encontrado con ID: " + pedido.getId(), 0);
            return findPedido(pedido.getId());
        } catch (SQLException e) {
            throw new MyException("Error al actualizar el pedido: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public boolean deletePedidoById(String id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM pedidos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new MyException("Error al eliminar el pedido: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public List<String[]> getAtrPedidos(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> resultList = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM pedidos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] fila = new String[atributos.length];
                for (int i = 0; i < atributos.length; i++) fila[i] = rs.getString(atributos[i]);
                resultList.add(fila);
            }
        } catch (SQLException e) { System.err.println("Error al obtener atributos de pedidos: " + e.getMessage()); }
        finally { if (conn != null) db.cerrarConexion(); }
        return resultList;
    }
}

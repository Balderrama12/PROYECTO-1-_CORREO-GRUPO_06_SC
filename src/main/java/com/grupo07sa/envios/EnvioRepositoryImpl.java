package com.grupo07sa.envios;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnvioRepositoryImpl implements EnvioRepository {

    private ClientDB db;

    public EnvioRepositoryImpl() { this.db = new ClientDB(); }

    @Override
    public List<EnvioDTO> getAllEnvios() {
        Connection conn = null;
        List<EnvioDTO> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM envios";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                EnvioDTO e = new EnvioDTO();
                e.setId(rs.getString("id"));
                e.setDireccion(rs.getString("direccion"));
                e.setCiudad(rs.getString("ciudad"));
                e.setEstado(rs.getString("estado"));
                e.setCodigoPostal(rs.getString("codigo_postal"));
                e.setPedidoId(rs.getString("pedido_id"));
                lista.add(e);
            }
        } catch (SQLException ex) {
            throw new MyException("Error al obtener envíos: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return lista;
    }

    @Override
    public EnvioDTO findEnvio(String id) {
        Connection conn = null;
        EnvioDTO e = null;
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM envios WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                e = new EnvioDTO();
                e.setId(rs.getString("id"));
                e.setDireccion(rs.getString("direccion"));
                e.setCiudad(rs.getString("ciudad"));
                e.setEstado(rs.getString("estado"));
                e.setCodigoPostal(rs.getString("codigo_postal"));
                e.setPedidoId(rs.getString("pedido_id"));
            } else throw new MyException("Envio no encontrado con ID: " + id, 0);
        } catch (SQLException ex) {
            throw new MyException("Error al buscar envío: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return e;
    }

    @Override
    public EnvioDTO createEnvio(String direccion, String ciudad, String estado, String codigo_postal, String pedido_id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO envios(direccion, ciudad, estado, codigo_postal, pedido_id) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, direccion);
            stmt.setString(2, ciudad);
            stmt.setString(3, estado);
            stmt.setString(4, codigo_postal);
            stmt.setLong(5, Long.parseLong(pedido_id));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("No se pudo crear envío", 0);
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return findEnvio(rs.getString(1));
            else throw new MyException("No se pudo obtener ID del envío", 0);
        } catch (SQLException ex) {
            throw new MyException("Error al crear envío: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public EnvioDTO updateEnvio(EnvioDTO envio) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "UPDATE envios SET direccion = ?, ciudad = ?, estado = ?, codigo_postal = ?, pedido_id = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, envio.getDireccion());
            stmt.setString(2, envio.getCiudad());
            stmt.setString(3, envio.getEstado());
            stmt.setString(4, envio.getCodigoPostal());
            stmt.setLong(5, Long.parseLong(envio.getPedidoId()));
            stmt.setInt(6, Integer.parseInt(envio.getId()));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("Envio no encontrado con ID: " + envio.getId(), 0);
            return findEnvio(envio.getId());
        } catch (SQLException ex) {
            throw new MyException("Error al actualizar envío: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public boolean deleteEnvioById(String id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM envios WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new MyException("Error al eliminar envío: " + ex.getMessage(), ex.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public List<String[]> getAtrEnvios(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM envios";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] fila = new String[atributos.length];
                for (int i = 0; i < atributos.length; i++) fila[i] = rs.getString(atributos[i]);
                lista.add(fila);
            }
        } catch (SQLException ex) { System.err.println("Error al obtener atributos envios: " + ex.getMessage()); }
        finally { if (conn != null) db.cerrarConexion(); }
        return lista;
    }
}


package com.grupo07sa.tiendas;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TiendaRepositoryImpl implements TiendaRepository {

    private ClientDB db;

    public TiendaRepositoryImpl() { this.db = new ClientDB(); }

    @Override
    public List<TiendaDTO> getAllTiendas() {
        Connection conn = null;
        List<TiendaDTO> tiendas = new ArrayList<>();

        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM tiendas";
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                TiendaDTO t = new TiendaDTO();
                t.setId(rs.getString("id"));
                t.setNombre(rs.getString("nombre"));
                t.setNit(rs.getString("nit"));
                t.setTelefono(rs.getString("telefono"));
                t.setUbicacion(rs.getString("ubicacion"));
                tiendas.add(t);
            }
        } catch (SQLException e) {
            throw new MyException("Error al obtener tiendas: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }

        return tiendas;
    }

    @Override
    public TiendaDTO findTienda(String id) {
        Connection conn = null;
        TiendaDTO tienda = null;

        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM tiendas WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setLong(1, Long.parseLong(id));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                tienda = new TiendaDTO();
                tienda.setId(rs.getString("id"));
                tienda.setNombre(rs.getString("nombre"));
                tienda.setNit(rs.getString("nit"));
                tienda.setTelefono(rs.getString("telefono"));
                tienda.setUbicacion(rs.getString("ubicacion"));
            } else {
                throw new MyException("Tienda no encontrada con ID: " + id, 0);
            }
        } catch (SQLException e) {
            throw new MyException("Error al buscar la tienda: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }

        return tienda;
    }

    @Override
    public TiendaDTO createTienda(String nombre, String nit, String telefono, String ubicacion) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO tiendas (nombre, nit, telefono, ubicacion) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, nombre);
            stmt.setString(2, nit);
            stmt.setString(3, telefono);
            stmt.setString(4, ubicacion);

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("No se pudo crear la tienda", 0);

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return findTienda(rs.getString(1));
            else throw new MyException("No se pudo obtener el ID de la nueva tienda", 0);

        } catch (SQLException e) {
            throw new MyException("Error al crear la tienda: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public TiendaDTO updateTienda(TiendaDTO tienda) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "UPDATE tiendas SET nombre = ?, nit = ?, telefono = ?, ubicacion = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, tienda.getNombre());
            stmt.setString(2, tienda.getNit());
            stmt.setString(3, tienda.getTelefono());
            stmt.setString(4, tienda.getUbicacion());
            stmt.setLong(5, Long.parseLong(tienda.getId()));

            int rows = stmt.executeUpdate();
            if (rows > 0) return findTienda(tienda.getId());
            else throw new MyException("Tienda no encontrada con ID: " + tienda.getId(), 0);

        } catch (SQLException e) {
            throw new MyException("Error al actualizar la tienda: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public boolean deleteTiendaById(String id) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM tiendas WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setLong(1, Long.parseLong(id));

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            throw new MyException("Error al eliminar la tienda: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public List<String[]> getAtrTiendas(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> resultList = new ArrayList<>();

        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM tiendas";
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] fila = new String[atributos.length];
                for (int i = 0; i < atributos.length; i++) fila[i] = rs.getString(atributos[i]);
                resultList.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener atributos de tiendas: " + e.getMessage());
        } finally { if (conn != null) db.cerrarConexion(); }

        return resultList;
    }
}

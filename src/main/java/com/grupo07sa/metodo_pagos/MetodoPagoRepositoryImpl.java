package com.grupo07sa.metodo_pagos;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MetodoPagoRepositoryImpl implements MetodoPagoRepository {

    private ClientDB db;

    public MetodoPagoRepositoryImpl() {
        this.db = new ClientDB();
    }

    @Override
    public List<MetodoPagoDTO> getAllMetodosPago() {
        Connection conn = null;
        List<MetodoPagoDTO> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM metodo_pagos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                MetodoPagoDTO m = new MetodoPagoDTO();
                m.setId(rs.getString("id"));
                m.setNombre(rs.getString("nombre"));
                m.setDescripcion(rs.getString("descripcion"));
                lista.add(m);
            }
        } catch (SQLException e) {
            throw new MyException("Error al obtener métodos de pago: " + e.getMessage(), e.getErrorCode());
        } finally {
            if (conn != null) db.cerrarConexion();
        }
        return lista;
    }

    @Override
    public MetodoPagoDTO findMetodoPago(String id) {
        Connection conn = null;
        MetodoPagoDTO m = null;
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM metodo_pagos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                m = new MetodoPagoDTO();
                m.setId(rs.getString("id"));
                m.setNombre(rs.getString("nombre"));
                m.setDescripcion(rs.getString("descripcion"));
            } else throw new MyException("Método de pago no encontrado con ID: " + id, 0);
        } catch (SQLException e) {
            throw new MyException("Error al buscar el método de pago: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
        return m;
    }

    @Override
    public MetodoPagoDTO createMetodoPago(String nombre, String descripcion) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO metodo_pagos(nombre, descripcion) VALUES(?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, nombre);
            stmt.setString(2, descripcion);

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("No se pudo crear el método de pago", 0);

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return findMetodoPago(rs.getString(1));
            else throw new MyException("No se pudo obtener el ID del método de pago", 0);
        } catch (SQLException e) {
            throw new MyException("Error al crear el método de pago: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public MetodoPagoDTO updateMetodoPago(MetodoPagoDTO metodoPago) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "UPDATE metodo_pagos SET nombre = ?, descripcion = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, metodoPago.getNombre());
            stmt.setString(2, metodoPago.getDescripcion());
            stmt.setInt(3, Integer.parseInt(metodoPago.getId()));

            int rows = stmt.executeUpdate();
            if (rows > 0) return findMetodoPago(metodoPago.getId());
            else throw new MyException("Método de pago no encontrado con ID: " + metodoPago.getId(), 0);
        } catch (SQLException e) {
            throw new MyException("Error al actualizar el método de pago: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public boolean deleteMetodoPagoById(String id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM metodo_pagos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new MyException("Error al eliminar el método de pago: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public List<String[]> getAtrMetodosPago(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> resultList = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM metodo_pagos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] fila = new String[atributos.length];
                for (int i = 0; i < atributos.length; i++) fila[i] = rs.getString(atributos[i]);
                resultList.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener atributos: " + e.getMessage());
        } finally { if (conn != null) db.cerrarConexion(); }
        return resultList;
    }
}

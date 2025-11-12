package com.grupo07sa.categorias;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepositoryImpl implements CategoriaRepository {

    private ClientDB db;

    public CategoriaRepositoryImpl() {
        this.db = new ClientDB();
    }

    @Override
    public List<CategoriaDTO> getAllCategorias() {
        Connection conn = null;
        List<CategoriaDTO> categorias = new ArrayList<>();

        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM categorias";
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                CategoriaDTO c = new CategoriaDTO();
                c.setId(rs.getString("id"));
                c.setNombre(rs.getString("nombre"));
                c.setDescripcion(rs.getString("descripcion"));
                categorias.add(c);
            }
        } catch (SQLException e) {
            throw new MyException("Error al obtener categorías: " + e.getMessage(), e.getErrorCode());
        } finally {
            if (conn != null) db.cerrarConexion();
        }

        return categorias;
    }

    @Override
    public CategoriaDTO findCategoria(String id) {
        Connection conn = null;
        CategoriaDTO categoria = null;

        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM categorias WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setLong(1, Long.parseLong(id)); // conversión a bigint

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                categoria = new CategoriaDTO();
                categoria.setId(rs.getString("id"));
                categoria.setNombre(rs.getString("nombre"));
                categoria.setDescripcion(rs.getString("descripcion"));
            } else {
                throw new MyException("Categoría no encontrada con ID: " + id, 0);
            }
        } catch (SQLException e) {
            throw new MyException("Error al buscar la categoría: " + e.getMessage(), e.getErrorCode());
        } finally {
            if (conn != null) db.cerrarConexion();
        }

        return categoria;
    }

    @Override
    public CategoriaDTO createCategoria(String nombre, String descripcion) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO categorias (nombre, descripcion) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, nombre);
            stmt.setString(2, descripcion);

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("No se pudo crear la categoría", 0);

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                String id = rs.getString(1);
                return findCategoria(id);
            } else {
                throw new MyException("No se pudo obtener el ID de la nueva categoría", 0);
            }
        } catch (SQLException e) {
            throw new MyException("Error al crear la categoría: " + e.getMessage(), e.getErrorCode());
        } finally {
            if (conn != null) db.cerrarConexion();
        }
    }

    @Override
    public CategoriaDTO updateCategoria(CategoriaDTO categoria) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "UPDATE categorias SET nombre = ?, descripcion = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, categoria.getNombre());
            stmt.setString(2, categoria.getDescripcion());
            stmt.setLong(3, Long.parseLong(categoria.getId()));

            int rows = stmt.executeUpdate();
            if (rows > 0) return findCategoria(categoria.getId());
            else throw new MyException("Categoría no encontrada con ID: " + categoria.getId(), 0);

        } catch (SQLException e) {
            throw new MyException("Error al actualizar la categoría: " + e.getMessage(), e.getErrorCode());
        } finally {
            if (conn != null) db.cerrarConexion();
        }
    }

    @Override
    public boolean deleteCategoriaById(String id) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM categorias WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setLong(1, Long.parseLong(id));

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            throw new MyException("Error al eliminar la categoría: " + e.getMessage(), e.getErrorCode());
        } finally {
            if (conn != null) db.cerrarConexion();
        }
    }

    @Override
    public List<String[]> getAtrCategorias(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> resultList = new ArrayList<>();

        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM categorias";
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] fila = new String[atributos.length];
                for (int i = 0; i < atributos.length; i++) {
                    fila[i] = rs.getString(atributos[i]);
                }
                resultList.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener atributos de categorías: " + e.getMessage());
        } finally {
            if (conn != null) db.cerrarConexion();
        }

        return resultList;
    }
}

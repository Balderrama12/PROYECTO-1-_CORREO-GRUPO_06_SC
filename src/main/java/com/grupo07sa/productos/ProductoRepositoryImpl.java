package com.grupo07sa.productos;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositoryImpl implements ProductoRepository {

    private ClientDB db;

    public ProductoRepositoryImpl() {
        this.db = new ClientDB();
    }

    @Override
    public List<ProductoDTO> getAllProductos() {
        Connection conn = null;
        List<ProductoDTO> productos = new ArrayList<>();

        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM productos";
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ProductoDTO p = new ProductoDTO();
                p.setId(rs.getString("id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                p.setFoto(rs.getString("foto"));
                p.setEstado(rs.getBoolean("estado"));
                p.setCategoriaId(rs.getString("categoria_id"));
                p.setTiendaId(rs.getString("tienda_id"));
                productos.add(p);
            }
        } catch (SQLException e) {
            throw new MyException("Error al obtener productos: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }

        return productos;
    }

    @Override
    public ProductoDTO findProducto(String id) {
        Connection conn = null;
        ProductoDTO p = null;

        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM productos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setLong(1, Long.parseLong(id));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                p = new ProductoDTO();
                p.setId(rs.getString("id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                p.setFoto(rs.getString("foto"));
                p.setEstado(rs.getBoolean("estado"));
                p.setCategoriaId(rs.getString("categoria_id"));
                p.setTiendaId(rs.getString("tienda_id"));
            } else {
                throw new MyException("Producto no encontrado con ID: " + id, 0);
            }
        } catch (SQLException e) {
            throw new MyException("Error al buscar producto: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }

        return p;
    }

    @Override
    public ProductoDTO createProducto(String nombre, String descripcion, Double precio, Integer stock, String foto, Boolean estado, String categoria_id, String tienda_id) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO productos (nombre, descripcion, precio, stock, foto, estado, categoria_id, tienda_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, nombre);
            stmt.setString(2, descripcion);
            stmt.setDouble(3, precio);
            stmt.setInt(4, stock);
            stmt.setString(5, foto);
            stmt.setBoolean(6, estado);
            stmt.setLong(7, Long.parseLong(categoria_id));
            stmt.setLong(8, Long.parseLong(tienda_id));

            int rows = stmt.executeUpdate();
            if (rows == 0) throw new MyException("No se pudo crear el producto", 0);

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return findProducto(rs.getString(1));
            else throw new MyException("No se pudo obtener el ID del nuevo producto", 0);

        } catch (SQLException e) {
            throw new MyException("Error al crear producto: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public ProductoDTO updateProducto(ProductoDTO p) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "UPDATE productos SET nombre=?, descripcion=?, precio=?, stock=?, foto=?, estado=?, categoria_id=?, tienda_id=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getDescripcion());
            stmt.setDouble(3, p.getPrecio());
            stmt.setInt(4, p.getStock());
            stmt.setString(5, p.getFoto());
            stmt.setBoolean(6, p.getEstado());
            stmt.setLong(7, Long.parseLong(p.getCategoriaId()));
            stmt.setLong(8, Long.parseLong(p.getTiendaId()));
            stmt.setLong(9, Long.parseLong(p.getId()));

            int rows = stmt.executeUpdate();
            if (rows > 0) return findProducto(p.getId());
            else throw new MyException("Producto no encontrado con ID: " + p.getId(), 0);

        } catch (SQLException e) {
            throw new MyException("Error al actualizar producto: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public boolean deleteProductoById(String id) {
        Connection conn = null;

        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM productos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setLong(1, Long.parseLong(id));

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            throw new MyException("Error al eliminar producto: " + e.getMessage(), e.getErrorCode());
        } finally { if (conn != null) db.cerrarConexion(); }
    }

    @Override
    public List<String[]> getAtrProductos(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> resultList = new ArrayList<>();

        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM productos";
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] fila = new String[atributos.length];
                for (int i = 0; i < atributos.length; i++)
                    fila[i] = rs.getString(atributos[i]);
                resultList.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener atributos de productos: " + e.getMessage());
        } finally { if (conn != null) db.cerrarConexion(); }

        return resultList;
    }
}

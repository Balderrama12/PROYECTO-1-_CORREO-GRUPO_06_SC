package com.grupo07sa.compras;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraRepositoryImpl implements CompraRepository {

    private ClientDB db;

    public CompraRepositoryImpl() { this.db = new ClientDB(); }

    @Override
    public List<CompraDTO> getAllCompras() {
        Connection conn = null;
        List<CompraDTO> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM compras";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                CompraDTO c = new CompraDTO();
                c.setId(rs.getString("id"));
                c.setFecha(rs.getString("fecha"));
                c.setHora(rs.getString("hora"));
                c.setTotal(rs.getString("total"));
                c.setDetallePagoId(rs.getString("detalle_pago_id"));
                c.setUserId(rs.getString("user_id"));
                c.setMetodoPagoId(rs.getString("metodo_pago_id"));
                lista.add(c);
            }
        } catch (SQLException ex) { throw new MyException("Error al obtener compras: " + ex.getMessage(), ex.getErrorCode()); }
        finally { if(conn!=null) db.cerrarConexion(); }
        return lista;
    }

    @Override
    public CompraDTO findCompra(String id) {
        Connection conn = null;
        CompraDTO c = null;
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM compras WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,Integer.parseInt(id));
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                c = new CompraDTO();
                c.setId(rs.getString("id"));
                c.setFecha(rs.getString("fecha"));
                c.setHora(rs.getString("hora"));
                c.setTotal(rs.getString("total"));
                c.setDetallePagoId(rs.getString("detalle_pago_id"));
                c.setUserId(rs.getString("user_id"));
                c.setMetodoPagoId(rs.getString("metodo_pago_id"));
            } else throw new MyException("Compra no encontrada con ID: "+id,0);
        } catch(SQLException ex){ throw new MyException("Error al buscar compra: "+ex.getMessage(), ex.getErrorCode()); }
        finally{ if(conn!=null) db.cerrarConexion(); }
        return c;
    }

    @Override
    public CompraDTO createCompra(String fecha, String hora, String total, String detalle_pago_id, String user_id, String metodo_pago_id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO compras(fecha,hora,total,detalle_pago_id,user_id,metodo_pago_id) VALUES(?,?,?,?,?,?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, fecha);
            stmt.setString(2, hora);
            stmt.setDouble(3, Double.parseDouble(total));
            stmt.setLong(4, Long.parseLong(detalle_pago_id));
            stmt.setLong(5, Long.parseLong(user_id));
            stmt.setLong(6, Long.parseLong(metodo_pago_id));

            int rows = stmt.executeUpdate();
            if(rows==0) throw new MyException("No se pudo crear compra",0);

            ResultSet rs = stmt.getGeneratedKeys();
            if(rs.next()) return findCompra(rs.getString(1));
            else throw new MyException("No se pudo obtener ID de la compra",0);
        } catch(SQLException ex){ throw new MyException("Error al crear compra: "+ex.getMessage(), ex.getErrorCode()); }
        finally{ if(conn!=null) db.cerrarConexion(); }
    }

    @Override
    public CompraDTO updateCompra(CompraDTO compra) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "UPDATE compras SET fecha=?, hora=?, total=?, detalle_pago_id=?, user_id=?, metodo_pago_id=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, compra.getFecha());
            stmt.setString(2, compra.getHora());
            stmt.setDouble(3, Double.parseDouble(compra.getTotal()));
            stmt.setLong(4, Long.parseLong(compra.getDetallePagoId()));
            stmt.setLong(5, Long.parseLong(compra.getUserId()));
            stmt.setLong(6, Long.parseLong(compra.getMetodoPagoId()));
            stmt.setInt(7, Integer.parseInt(compra.getId()));

            int rows = stmt.executeUpdate();
            if(rows > 0) return findCompra(compra.getId());
            else throw new MyException("Compra no encontrada con ID: " + compra.getId(), 0);
        } catch(SQLException ex) {
            throw new MyException("Error al actualizar compra: " + ex.getMessage(), ex.getErrorCode());
        } finally {
            if(conn != null) db.cerrarConexion();
        }
    }

    @Override
    public boolean deleteCompraById(String id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM compras WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch(SQLException ex) {
            throw new MyException("Error al eliminar compra: " + ex.getMessage(), ex.getErrorCode());
        } finally {
            if(conn != null) db.cerrarConexion();
        }
    }

    @Override
    public List<String[]> getAtrCompras(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> resultList = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT " + atrs + " FROM compras";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                String[] fila = new String[atributos.length];
                for(int i = 0; i < atributos.length; i++) {
                    fila[i] = rs.getString(atributos[i]);
                }
                resultList.add(fila);
            }
        } catch(SQLException ex) {
            System.err.println("Error al obtener atributos de compras: " + ex.getMessage());
        } finally {
            if(conn != null) db.cerrarConexion();
        }
        return resultList;
    }
}

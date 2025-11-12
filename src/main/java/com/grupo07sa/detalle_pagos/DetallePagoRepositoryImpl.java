package com.grupo07sa.detalle_pagos;

import com.grupo07sa.client.ClientDB;
import com.grupo07sa.help.MyException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetallePagoRepositoryImpl implements DetallePagoRepository {

    private ClientDB db;

    public DetallePagoRepositoryImpl() { this.db = new ClientDB(); }

    @Override
    public List<DetallePagoDTO> getAllDetalles() {
        Connection conn = null;
        List<DetallePagoDTO> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM detalle_pagos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                DetallePagoDTO d = new DetallePagoDTO();
                d.setId(rs.getString("id"));
                d.setFecha(rs.getString("fecha"));
                d.setHora(rs.getString("hora"));
                d.setMonto(rs.getString("monto"));
                d.setSaldo(rs.getString("saldo"));
                d.setPagoId(rs.getString("pago_id"));
                lista.add(d);
            }
        } catch (SQLException ex) { throw new MyException("Error al obtener detalles: " + ex.getMessage(), ex.getErrorCode()); }
        finally { if(conn!=null) db.cerrarConexion(); }
        return lista;
    }

    @Override
    public DetallePagoDTO findDetalle(String id) {
        Connection conn = null;
        DetallePagoDTO d = null;
        try {
            conn = db.establecerConexion();
            String sql = "SELECT * FROM detalle_pagos WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                d = new DetallePagoDTO();
                d.setId(rs.getString("id"));
                d.setFecha(rs.getString("fecha"));
                d.setHora(rs.getString("hora"));
                d.setMonto(rs.getString("monto"));
                d.setSaldo(rs.getString("saldo"));
                d.setPagoId(rs.getString("pago_id"));
            } else throw new MyException("Detalle no encontrado con ID: " + id,0);
        } catch(SQLException ex){ throw new MyException("Error al buscar detalle: "+ex.getMessage(), ex.getErrorCode()); }
        finally{ if(conn!=null) db.cerrarConexion(); }
        return d;
    }

    @Override
    public DetallePagoDTO createDetalle(String fecha, String hora, String monto, String saldo, String pago_id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "INSERT INTO detalle_pagos(fecha,hora,monto,saldo,pago_id) VALUES(?,?,?,?,?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, fecha);
            stmt.setString(2, hora);
            stmt.setDouble(3, Double.parseDouble(monto));
            stmt.setDouble(4, Double.parseDouble(saldo));
            stmt.setLong(5, Long.parseLong(pago_id));

            int rows = stmt.executeUpdate();
            if(rows==0) throw new MyException("No se pudo crear detalle",0);

            ResultSet rs = stmt.getGeneratedKeys();
            if(rs.next()) return findDetalle(rs.getString(1));
            else throw new MyException("No se pudo obtener ID del detalle",0);
        } catch(SQLException ex){ throw new MyException("Error al crear detalle: "+ex.getMessage(), ex.getErrorCode()); }
        finally{ if(conn!=null) db.cerrarConexion(); }
    }

    @Override
    public DetallePagoDTO updateDetalle(DetallePagoDTO detalle) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "UPDATE detalle_pagos SET fecha=?, hora=?, monto=?, saldo=?, pago_id=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, detalle.getFecha());
            stmt.setString(2, detalle.getHora());
            stmt.setDouble(3, Double.parseDouble(detalle.getMonto()));
            stmt.setDouble(4, Double.parseDouble(detalle.getSaldo()));
            stmt.setLong(5, Long.parseLong(detalle.getPagoId()));
            stmt.setInt(6, Integer.parseInt(detalle.getId()));

            int rows = stmt.executeUpdate();
            if(rows==0) throw new MyException("Detalle no encontrado con ID: "+detalle.getId(),0);
            return findDetalle(detalle.getId());
        } catch(SQLException ex){ throw new MyException("Error al actualizar detalle: "+ex.getMessage(), ex.getErrorCode()); }
        finally{ if(conn!=null) db.cerrarConexion(); }
    }

    @Override
    public boolean deleteDetalleById(String id) {
        Connection conn = null;
        try {
            conn = db.establecerConexion();
            String sql = "DELETE FROM detalle_pagos WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,Integer.parseInt(id));
            return stmt.executeUpdate() > 0;
        } catch(SQLException ex){ throw new MyException("Error al eliminar detalle: "+ex.getMessage(), ex.getErrorCode()); }
        finally{ if(conn!=null) db.cerrarConexion(); }
    }

    @Override
    public List<String[]> getAtrDetalles(String[] atributos, String atrs) {
        Connection conn = null;
        List<String[]> lista = new ArrayList<>();
        try {
            conn = db.establecerConexion();
            String sql = "SELECT "+atrs+" FROM detalle_pagos";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                String[] fila = new String[atributos.length];
                for(int i=0;i<atributos.length;i++) fila[i]=rs.getString(atributos[i]);
                lista.add(fila);
            }
        } catch(SQLException ex){ System.err.println("Error atributos detalle: "+ex.getMessage()); }
        finally{ if(conn!=null) db.cerrarConexion(); }
        return lista;
    }
}

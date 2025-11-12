package com.grupo07sa.pedidos;

import java.lang.reflect.Field;

public class PedidoDTO {

    private String id;
    private String fecha;
    private String hora;
    private String total;
    private String user_id;
    private String tienda_id;

    public PedidoDTO() {
        this.id = null;
        this.fecha = null;
        this.hora = null;
        this.total = null;
        this.user_id = null;
        this.tienda_id = null;
    }

    // ======== VALIDACIONES ========
    public boolean isValidId() { return id != null && !id.trim().isEmpty(); }
    public boolean isValidFecha() { return fecha != null && !fecha.trim().isEmpty(); }
    public boolean isValidHora() { return hora != null && !hora.trim().isEmpty(); }
    public boolean isValidTotal() { return total != null && !total.trim().isEmpty(); }
    public boolean isValidUserId() { return user_id != null; }
    public boolean isValidTiendaId() { return tienda_id != null; }

    public boolean isValidCreate() {
        return isValidFecha() && isValidHora() && isValidTotal() && isValidUserId() && isValidTiendaId();
    }

    public boolean isValidUpdate() {
        if (!isValidId()) { System.out.println("ID inválido"); return false; }
        return true;
    }

    // ======== REFLEXIÓN DINÁMICA ========
    public void setAttribute(String attributeName, String value) {
        try {
            Field field = this.getClass().getDeclaredField(attributeName);
            field.setAccessible(true);
            Object convertedValue = convertToFieldType(field.getType(), value);
            field.set(this, convertedValue);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.out.println("Error al asignar el atributo: " + attributeName);
            e.printStackTrace();
        }
    }

    private Object convertToFieldType(Class<?> type, String value) {
        if (type.equals(String.class)) return value;
        if (type.equals(Boolean.class)) return Boolean.valueOf(value);
        if (type.equals(Double.class)) return Double.valueOf(value);
        return value;
    }

    // ======== MATRIZ PARA INTERFAZ ========
    public String[][] PedidoToMatriz() {
        String[][] matriz = new String[2][6];
        matriz[0] = new String[]{"ID", "FECHA", "HORA", "TOTAL", "USER_ID", "TIENDA_ID"};
        matriz[1][0] = id != null ? id : "";
        matriz[1][1] = fecha != null ? fecha : "";
        matriz[1][2] = hora != null ? hora : "";
        matriz[1][3] = total != null ? total : "";
        matriz[1][4] = user_id != null ? user_id : "";
        matriz[1][5] = tienda_id != null ? tienda_id : "";
        return matriz;
    }

    // ======== GETTERS & SETTERS ========
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getTotal() { return total; }
    public void setTotal(String total) { this.total = total; }

    public String getUserId() { return user_id; }
    public void setUserId(String user_id) { this.user_id = user_id; }

    public String getTiendaId() { return tienda_id; }
    public void setTiendaId(String tienda_id) { this.tienda_id = tienda_id; }

    @Override
    public String toString() {
        return "PedidoDTO{" +
                "id='" + id + '\'' +
                ", fecha='" + fecha + '\'' +
                ", hora='" + hora + '\'' +
                ", total=" + total +
                ", user_id='" + user_id + '\'' +
                ", tienda_id='" + tienda_id + '\'' +
                '}';
    }
}

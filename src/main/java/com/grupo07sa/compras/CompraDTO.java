package com.grupo07sa.compras;

import java.lang.reflect.Field;

public class CompraDTO {

    private String id;
    private String fecha;
    private String hora;
    private String total;
    private String detalle_pago_id;
    private String user_id;
    private String metodo_pago_id;

    public CompraDTO() {
        this.id = null;
        this.fecha = null;
        this.hora = null;
        this.total = null;
        this.detalle_pago_id = null;
        this.user_id = null;
        this.metodo_pago_id = null;
    }

    // ======== VALIDACIONES ========
    public boolean isValidId() { return id != null && !id.trim().isEmpty(); }
    public boolean isValidFecha() { return fecha != null && !fecha.trim().isEmpty(); }
    public boolean isValidHora() { return hora != null && !hora.trim().isEmpty(); }
    public boolean isValidTotal() { return total != null; }
    public boolean isValidDetallePagoId() { return detalle_pago_id != null; }
    public boolean isValidUserId() { return user_id != null; }
    public boolean isValidMetodoPagoId() { return metodo_pago_id != null; }

    public boolean isValidCreate() {
        return isValidFecha() && isValidHora() && isValidTotal() && isValidDetallePagoId() 
               && isValidUserId() && isValidMetodoPagoId();
    }

    public boolean isValidUpdate() { return isValidId(); }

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
        if (type.equals(Double.class)) return Double.valueOf(value);
        if (type.equals(Integer.class)) return Integer.valueOf(value);
        if (type.equals(Boolean.class)) return Boolean.valueOf(value);
        return value;
    }

    // ======== MATRIZ PARA INTERFAZ ========
    public String[][] CompraToMatriz() {
        String[][] matriz = new String[2][7];
        matriz[0] = new String[]{"ID", "FECHA", "HORA", "TOTAL", "DETALLE_PAGO_ID", "USER_ID", "METODO_PAGO_ID"};
        matriz[1][0] = id != null ? id : "";
        matriz[1][1] = fecha != null ? fecha : "";
        matriz[1][2] = hora != null ? hora : "";
        matriz[1][3] = total != null ? total : "";
        matriz[1][4] = detalle_pago_id != null ? detalle_pago_id : "";
        matriz[1][5] = user_id != null ? user_id : "";
        matriz[1][6] = metodo_pago_id != null ? metodo_pago_id : "";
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

    public String getDetallePagoId() { return detalle_pago_id; }
    public void setDetallePagoId(String detalle_pago_id) { this.detalle_pago_id = detalle_pago_id; }

    public String getUserId() { return user_id; }
    public void setUserId(String user_id) { this.user_id = user_id; }

    public String getMetodoPagoId() { return metodo_pago_id; }
    public void setMetodoPagoId(String metodo_pago_id) { this.metodo_pago_id = metodo_pago_id; }

    @Override
    public String toString() {
        return "CompraDTO{" +
                "id='" + id + '\'' +
                ", fecha='" + fecha + '\'' +
                ", hora='" + hora + '\'' +
                ", total='" + total + '\'' +
                ", detalle_pago_id='" + detalle_pago_id + '\'' +
                ", user_id='" + user_id + '\'' +
                ", metodo_pago_id='" + metodo_pago_id + '\'' +
                '}';
    }
}


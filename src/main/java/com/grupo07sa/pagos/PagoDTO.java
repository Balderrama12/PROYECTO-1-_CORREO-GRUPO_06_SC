package com.grupo07sa.pagos;

import java.lang.reflect.Field;

public class PagoDTO {

    private String id;
    private String fecha;
    private String hora;
    private String monto;
    private String tipo_pago;
    private String pedido_id;

    public PagoDTO() {
        this.id = null;
        this.fecha = null;
        this.hora = null;
        this.monto = null;
        this.tipo_pago = null;
        this.pedido_id = null;
    }

    // ======== VALIDACIONES ========
    public boolean isValidId() { return id != null && !id.trim().isEmpty(); }
    public boolean isValidFecha() { return fecha != null && !fecha.trim().isEmpty(); }
    public boolean isValidHora() { return hora != null && !hora.trim().isEmpty(); }
    public boolean isValidMonto() { return monto != null; }
    public boolean isValidTipoPago() { return tipo_pago != null && !tipo_pago.trim().isEmpty(); }
    public boolean isValidPedidoId() { return pedido_id != null; }

    public boolean isValidCreate() {
        return isValidFecha() && isValidHora() && isValidMonto() && isValidTipoPago() && isValidPedidoId();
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
    public String[][] PagoToMatriz() {
        String[][] matriz = new String[2][6];
        matriz[0] = new String[]{"ID", "FECHA", "HORA", "MONTO", "TIPO_PAGO", "PEDIDO_ID"};
        matriz[1][0] = id != null ? id : "";
        matriz[1][1] = fecha != null ? fecha : "";
        matriz[1][2] = hora != null ? hora : "";
        matriz[1][3] = monto != null ? monto : "";
        matriz[1][4] = tipo_pago != null ? tipo_pago : "";
        matriz[1][5] = pedido_id != null ? pedido_id : "";
        return matriz;
    }

    // ======== GETTERS & SETTERS ========
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getMonto() { return monto; }
    public void setMonto(String monto) { this.monto = monto; }

    public String getTipoPago() { return tipo_pago; }
    public void setTipoPago(String tipo_pago) { this.tipo_pago = tipo_pago; }

    public String getPedidoId() { return pedido_id; }
    public void setPedidoId(String pedido_id) { this.pedido_id = pedido_id; }

    @Override
    public String toString() {
        return "PagoDTO{" +
                "id='" + id + '\'' +
                ", fecha='" + fecha + '\'' +
                ", hora='" + hora + '\'' +
                ", monto='" + monto + '\'' +
                ", tipo_pago='" + tipo_pago + '\'' +
                ", pedido_id='" + pedido_id + '\'' +
                '}';
    }
}


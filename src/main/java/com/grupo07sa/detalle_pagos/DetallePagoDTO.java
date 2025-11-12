package com.grupo07sa.detalle_pagos;

import java.lang.reflect.Field;

public class DetallePagoDTO {

    private String id;
    private String fecha;
    private String hora;
    private String monto;
    private String saldo;
    private String pago_id;

    public DetallePagoDTO() {
        this.id = null;
        this.fecha = null;
        this.hora = null;
        this.monto = null;
        this.saldo = null;
        this.pago_id = null;
    }

    // ======== VALIDACIONES ========
    public boolean isValidId() { return id != null && !id.trim().isEmpty(); }
    public boolean isValidFecha() { return fecha != null && !fecha.trim().isEmpty(); }
    public boolean isValidHora() { return hora != null && !hora.trim().isEmpty(); }
    public boolean isValidMonto() { return monto != null; }
    public boolean isValidSaldo() { return saldo != null; }
    public boolean isValidPagoId() { return pago_id != null; }

    public boolean isValidCreate() {
        return isValidFecha() && isValidHora() && isValidMonto() && isValidSaldo() && isValidPagoId();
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
    public String[][] DetallePagoToMatriz() {
        String[][] matriz = new String[2][6];
        matriz[0] = new String[]{"ID", "FECHA", "HORA", "MONTO", "SALDO", "PAGO_ID"};
        matriz[1][0] = id != null ? id : "";
        matriz[1][1] = fecha != null ? fecha : "";
        matriz[1][2] = hora != null ? hora : "";
        matriz[1][3] = monto != null ? monto : "";
        matriz[1][4] = saldo != null ? saldo : "";
        matriz[1][5] = pago_id != null ? pago_id : "";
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

    public String getSaldo() { return saldo; }
    public void setSaldo(String saldo) { this.saldo = saldo; }

    public String getPagoId() { return pago_id; }
    public void setPagoId(String pago_id) { this.pago_id = pago_id; }

    @Override
    public String toString() {
        return "DetallePagoDTO{" +
                "id='" + id + '\'' +
                ", fecha='" + fecha + '\'' +
                ", hora='" + hora + '\'' +
                ", monto='" + monto + '\'' +
                ", saldo='" + saldo + '\'' +
                ", pago_id='" + pago_id + '\'' +
                '}';
    }
}

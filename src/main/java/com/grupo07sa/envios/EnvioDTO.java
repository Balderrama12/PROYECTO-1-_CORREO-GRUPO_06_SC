package com.grupo07sa.envios;

import java.lang.reflect.Field;

public class EnvioDTO {

    private String id;
    private String direccion;
    private String ciudad;
    private String estado;
    private String codigo_postal;
    private String pedido_id;

    public EnvioDTO() {
        this.id = null;
        this.direccion = null;
        this.ciudad = null;
        this.estado = null;
        this.codigo_postal = null;
        this.pedido_id = null;
    }

    // ======== VALIDACIONES ========
    public boolean isValidId() { return id != null && !id.trim().isEmpty(); }
    public boolean isValidDireccion() { return direccion != null && !direccion.trim().isEmpty(); }
    public boolean isValidCiudad() { return ciudad != null && !ciudad.trim().isEmpty(); }
    public boolean isValidEstado() { return estado != null && !estado.trim().isEmpty(); }
    public boolean isValidCodigoPostal() { return codigo_postal != null && !codigo_postal.trim().isEmpty(); }
    public boolean isValidPedidoId() { return pedido_id != null; }

    public boolean isValidCreate() {
        return isValidDireccion() && isValidCiudad() && isValidCodigoPostal() && isValidPedidoId();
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
        if (type.equals(Integer.class)) return Integer.valueOf(value);
        return value;
    }

    // ======== MATRIZ PARA INTERFAZ ========
    public String[][] EnvioToMatriz() {
        String[][] matriz = new String[2][6];
        matriz[0] = new String[]{"ID", "DIRECCION", "CIUDAD", "ESTADO", "CODIGO_POSTAL", "PEDIDO_ID"};
        matriz[1][0] = id != null ? id : "";
        matriz[1][1] = direccion != null ? direccion : "";
        matriz[1][2] = ciudad != null ? ciudad : "";
        matriz[1][3] = estado != null ? estado : "";
        matriz[1][4] = codigo_postal != null ? codigo_postal : "";
        matriz[1][5] = pedido_id != null ? pedido_id : "";
        return matriz;
    }

    // ======== GETTERS & SETTERS ========
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getCodigoPostal() { return codigo_postal; }
    public void setCodigoPostal(String codigo_postal) { this.codigo_postal = codigo_postal; }

    public String getPedidoId() { return pedido_id; }
    public void setPedidoId(String pedido_id) { this.pedido_id = pedido_id; }

    @Override
    public String toString() {
        return "EnvioDTO{" +
                "id='" + id + '\'' +
                ", direccion='" + direccion + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", estado='" + estado + '\'' +
                ", codigo_postal='" + codigo_postal + '\'' +
                ", pedido_id='" + pedido_id + '\'' +
                '}';
    }
}

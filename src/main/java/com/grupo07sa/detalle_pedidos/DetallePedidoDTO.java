package com.grupo07sa.detalle_pedidos;

import java.lang.reflect.Field;

public class DetallePedidoDTO {

    private String id;
    private String cantidad;
    private String subtotal;
    private String pedido_id;
    private String producto_id;

    public DetallePedidoDTO() {
        this.id = null;
        this.cantidad = null;
        this.subtotal = null;
        this.pedido_id = null;
        this.producto_id = null;
    }

    // ======== VALIDACIONES ========
    public boolean isValidId() { return id != null && !id.trim().isEmpty(); }
    public boolean isValidCantidad() { return cantidad != null && !cantidad.trim().isEmpty(); }
    public boolean isValidSubtotal() { return subtotal != null && !subtotal.trim().isEmpty(); }
    public boolean isValidPedidoId() { return pedido_id != null; }
    public boolean isValidProductoId() { return producto_id != null; }

    public boolean isValidCreate() {
        return isValidCantidad() && isValidSubtotal() && isValidPedidoId() && isValidProductoId();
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
    public String[][] DetallePedidoToMatriz() {
        String[][] matriz = new String[2][5];
        matriz[0] = new String[]{"ID", "CANTIDAD", "SUBTOTAL", "PEDIDO_ID", "PRODUCTO_ID"};
        matriz[1][0] = id != null ? id : "";
        matriz[1][1] = cantidad != null ? cantidad : "";
        matriz[1][2] = subtotal != null ? subtotal : "";
        matriz[1][3] = pedido_id != null ? pedido_id : "";
        matriz[1][4] = producto_id != null ? producto_id : "";
        return matriz;
    }

    // ======== GETTERS & SETTERS ========
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCantidad() { return cantidad; }
    public void setCantidad(String cantidad) { this.cantidad = cantidad; }

    public String getSubtotal() { return subtotal; }
    public void setSubtotal(String subtotal) { this.subtotal = subtotal; }

    public String getPedidoId() { return pedido_id; }
    public void setPedidoId(String pedido_id) { this.pedido_id = pedido_id; }

    public String getProductoId() { return producto_id; }
    public void setProductoId(String producto_id) { this.producto_id = producto_id; }

    @Override
    public String toString() {
        return "DetallePedidoDTO{" +
                "id='" + id + '\'' +
                ", cantidad=" + cantidad +
                ", subtotal=" + subtotal +
                ", pedido_id='" + pedido_id + '\'' +
                ", producto_id='" + producto_id + '\'' +
                '}';
    }
}

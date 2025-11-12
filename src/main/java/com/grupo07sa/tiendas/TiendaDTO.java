package com.grupo07sa.tiendas;

import java.lang.reflect.Field;

public class TiendaDTO {

    private String id;
    private String nombre;
    private String nit;
    private String telefono;
    private String ubicacion;

    public TiendaDTO() {
        this.id = null;
        this.nombre = null;
        this.nit = null;
        this.telefono = null;
        this.ubicacion = null;
    }

    // ======== VALIDACIONES ========
    public boolean isValidId() {
        return id != null && !id.trim().isEmpty();
    }

    public boolean isValidNombre() {
        return nombre != null && !nombre.trim().isEmpty();
    }

    public boolean isValidCreate() {
        return isValidNombre();
    }

    public boolean isValidUpdate() {
        if (!isValidId()) {
            System.out.println("ID inválido");
            return false;
        }
        if (nombre != null && nombre.trim().isEmpty()) {
            System.out.println("Nombre no debe estar vacío");
            return false;
        }
        return true;
    }

    // ======== REFLEXIÓN DINÁMICA ========
    public void setAttribute(String attributeName, String value) {
        try {
            Field field = this.getClass().getDeclaredField(attributeName);
            field.setAccessible(true);
            field.set(this, convertToFieldType(field.getType(), value));
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.out.println("Error al asignar el atributo: " + attributeName);
            e.printStackTrace();
        }
    }

    private Object convertToFieldType(Class<?> type, String value) {
        if (type.equals(String.class)) {
            return value;
        } else if (type.equals(Boolean.class)) {
            return Boolean.valueOf(value);
        }
        throw new IllegalArgumentException("Tipo no soportado: " + type);
    }

    // ======== MATRIZ PARA INTERFAZ ========
    public String[][] TiendaToMatriz() {
        String[][] matriz = new String[2][5]; // encabezado + datos

        matriz[0] = new String[]{"ID", "NOMBRE", "NIT", "TELEFONO", "UBICACION"};

        matriz[1][0] = this.id != null ? this.id : "";
        matriz[1][1] = this.nombre != null ? this.nombre : "";
        matriz[1][2] = this.nit != null ? this.nit : "";
        matriz[1][3] = this.telefono != null ? this.telefono : "";
        matriz[1][4] = this.ubicacion != null ? this.ubicacion : "";

        return matriz;
    }

    // ======== GETTERS & SETTERS ========
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    @Override
    public String toString() {
        return "TiendaDTO{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", nit='" + nit + '\'' +
                ", telefono='" + telefono + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                '}';
    }
}


package com.grupo07sa.categorias;

import java.lang.reflect.Field;

public class CategoriaDTO {

    private String id;
    private String nombre;
    private String descripcion;

    public CategoriaDTO() {
        this.id = null;
        this.nombre = null;
        this.descripcion = null;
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
    public String[][] CategoriaToMatriz() {
        String[][] matriz = new String[2][3]; // encabezado + datos

        matriz[0] = new String[]{"ID", "NOMBRE", "DESCRIPCION"};

        matriz[1][0] = this.id != null ? this.id : "";
        matriz[1][1] = this.nombre != null ? this.nombre : "";
        matriz[1][2] = this.descripcion != null ? this.descripcion : "";

        return matriz;
    }

    // ======== GETTERS & SETTERS ========
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "CategoriaDTO{"
                + "id='" + id + '\''
                + ", nombre='" + nombre + '\''
                + ", descripcion='" + descripcion + '\''
                + '}';
    }
}

package com.grupo07sa.productos;

import java.lang.reflect.Field;

public class ProductoDTO {

    private String id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private String foto;
    private Boolean estado;
    private String categoria_id;
    private String tienda_id;

    public ProductoDTO() {
        this.id = null;
        this.nombre = null;
        this.descripcion = null;
        this.precio = null;
        this.stock = null;
        this.foto = null;
        this.estado = null;
        this.categoria_id = null;
        this.tienda_id = null;
    }

    // ======== VALIDACIONES ========
    public boolean isValidId() {
        return id != null && !id.trim().isEmpty();
    }

    public boolean isValidNombre() {
        return nombre != null && !nombre.trim().isEmpty();
    }

    public boolean isValidPrecio() {
        return precio != null && precio >= 0;
    }

    public boolean isValidStock() {
        return stock != null && stock >= 0;
    }

    public boolean isValidCreate() {
        return isValidNombre() && isValidPrecio() && isValidStock();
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
        if (value == null) return null;
        if (type.equals(String.class)) return value;
        if (type.equals(Double.class)) return Double.parseDouble(value);
        if (type.equals(Integer.class)) return Integer.parseInt(value);
        if (type.equals(Boolean.class)) return Boolean.parseBoolean(value);
        return null;
    }

    // ======== MATRIZ PARA INTERFAZ ========
    public String[][] ProductoToMatriz() {
        String[][] matriz = new String[2][9];
        matriz[0] = new String[]{"ID", "NOMBRE", "DESCRIPCION", "PRECIO", "STOCK", "FOTO", "ESTADO", "CATEGORIA_ID", "TIENDA_ID"};

        matriz[1][0] = this.id != null ? this.id : "";
        matriz[1][1] = this.nombre != null ? this.nombre : "";
        matriz[1][2] = this.descripcion != null ? this.descripcion : "";
        matriz[1][3] = this.precio != null ? String.valueOf(this.precio) : "";
        matriz[1][4] = this.stock != null ? String.valueOf(this.stock) : "";
        matriz[1][5] = this.foto != null ? this.foto : "";
        matriz[1][6] = this.estado != null ? String.valueOf(this.estado) : "";
        matriz[1][7] = this.categoria_id != null ? this.categoria_id : "";
        matriz[1][8] = this.tienda_id != null ? this.tienda_id : "";
        return matriz;
    }

    // ======== GETTERS & SETTERS ========
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }

    public String getCategoriaId() { return categoria_id; }
    public void setCategoriaId(String categoria_id) { this.categoria_id = categoria_id; }

    public String getTiendaId() { return tienda_id; }
    public void setTiendaId(String tienda_id) { this.tienda_id = tienda_id; }

    @Override
    public String toString() {
        return "ProductoDTO{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", foto='" + foto + '\'' +
                ", estado=" + estado +
                ", categoria_id='" + categoria_id + '\'' +
                ", tienda_id='" + tienda_id + '\'' +
                '}';
    }
}


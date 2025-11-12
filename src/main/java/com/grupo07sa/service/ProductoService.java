package com.grupo07sa.service;

import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.productos.ProductoDTO;
import com.grupo07sa.productos.ProductoRepositoryImpl;
import java.util.List;

public class ProductoService {

    private final ProductoRepositoryImpl productoRepository;

    public ProductoService() {
        this.productoRepository = new ProductoRepositoryImpl();
    }

    public ResponseDTO all() {
        List<ProductoDTO> productos = null;
        String error = null;

        try {
            productos = productoRepository.getAllProductos();
        } catch (Exception e) {
            error = "Error al obtener los productos: " + e.getMessage();
        }

        String title = "Lista de Productos";
        String[][] data = null;

        if (productos != null) {
            data = new String[productos.size() + 1][9];
            data[0] = new String[]{"ID", "NOMBRE", "DESCRIPCION", "PRECIO", "STOCK", "FOTO", "ESTADO", "CATEGORIA_ID", "TIENDA_ID"};

            for (int i = 0; i < productos.size(); i++) {
                ProductoDTO p = productos.get(i);
                data[i + 1][0] = p.getId();
                data[i + 1][1] = p.getNombre();
                data[i + 1][2] = p.getDescripcion();
                data[i + 1][3] = p.getPrecio() != null ? String.valueOf(p.getPrecio()) : "";
                data[i + 1][4] = p.getStock() != null ? String.valueOf(p.getStock()) : "";
                data[i + 1][5] = p.getFoto();
                data[i + 1][6] = p.getEstado() != null ? String.valueOf(p.getEstado()) : "";
                data[i + 1][7] = p.getCategoriaId();
                data[i + 1][8] = p.getTiendaId();
            }
        }

        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> productos = null;
        String error = null;

        try {
            productos = productoRepository.getAtrProductos(atributos, atrs);
        } catch (Exception e) {
            error = "Error al obtener productos: " + e.getMessage();
        }

        String title = "Lista de Productos por Atributos";
        String[][] data = null;

        if (productos != null) {
            data = new String[productos.size() + 1][atributos.length];
            for (int i = 0; i < atributos.length; i++) data[0][i] = atributos[i].toUpperCase();

            for (int i = 0; i < productos.size(); i++)
                System.arraycopy(productos.get(i), 0, data[i + 1], 0, atributos.length);
        }

        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO find(String[][] atributosValor) {
        ProductoDTO producto = new ProductoDTO();
        String error = null;

        for (String[] atrVal : atributosValor) producto.setAttribute(atrVal[0], atrVal[1]);

        if (!producto.isValidId()) {
            error = "ID inválido para búsqueda";
            return new ResponseDTO("Buscar producto", null, error);
        }

        try {
            producto = productoRepository.findProducto(producto.getId());
        } catch (Exception e) {
            error = "Error al buscar producto: " + e.getMessage();
            producto = null;
        }

        return new ResponseDTO("Mostrar producto", producto != null ? producto.ProductoToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor) {
        ProductoDTO producto = new ProductoDTO();
        String error = null;

        for (String[] atrVal : atributosValor) producto.setAttribute(atrVal[0], atrVal[1]);

        try {
            if (producto.isValidCreate()) {
                producto = productoRepository.createProducto(
                        producto.getNombre(),
                        producto.getDescripcion(),
                        producto.getPrecio(),
                        producto.getStock(),
                        producto.getFoto(),
                        producto.getEstado(),
                        producto.getCategoriaId(),
                        producto.getTiendaId()
                );
            } else {
                error = "Datos inválidos para crear producto";
            }
        } catch (Exception e) {
            error = "Error al crear producto: " + e.getMessage();
        }

        return new ResponseDTO("Crear producto", producto.ProductoToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor) {
        String error = null;
        ProductoDTO productoRequest = new ProductoDTO();

        for (String[] atrVal : atributosValor) productoRequest.setAttribute(atrVal[0], atrVal[1]);

        if (!productoRequest.isValidUpdate()) {
            error = "Error de validación para actualización";
            return new ResponseDTO("Actualizar producto", null, error);
        }

        try {
            ProductoDTO producto = productoRepository.findProducto(productoRequest.getId());
            if (producto == null) {
                error = "Producto no encontrado";
                return new ResponseDTO("Actualizar producto", null, error);
            }

            if (productoRequest.getNombre() != null) producto.setNombre(productoRequest.getNombre());
            if (productoRequest.getDescripcion() != null) producto.setDescripcion(productoRequest.getDescripcion());
            if (productoRequest.getPrecio() != null) producto.setPrecio(productoRequest.getPrecio());
            if (productoRequest.getStock() != null) producto.setStock(productoRequest.getStock());
            if (productoRequest.getFoto() != null) producto.setFoto(productoRequest.getFoto());
            if (productoRequest.getEstado() != null) producto.setEstado(productoRequest.getEstado());
            if (productoRequest.getCategoriaId() != null) producto.setCategoriaId(productoRequest.getCategoriaId());
            if (productoRequest.getTiendaId() != null) producto.setTiendaId(productoRequest.getTiendaId());

            producto = productoRepository.updateProducto(producto);
            return new ResponseDTO("Actualizar producto", producto.ProductoToMatriz(), error);

        } catch (Exception e) {
            error = "Error al actualizar producto: " + e.getMessage();
            return new ResponseDTO("Actualizar producto", null, error);
        }
    }

    public ResponseDTO delete(String[][] atributosValor) {
        String error = null;
        ProductoDTO producto = new ProductoDTO();

        for (String[] atrVal : atributosValor) producto.setAttribute(atrVal[0], atrVal[1]);

        if (!producto.isValidId()) {
            error = "ID inválido para eliminación";
            return new ResponseDTO("Eliminar producto", null, error);
        }

        try {
            boolean deleted = productoRepository.deleteProductoById(producto.getId());
            if (!deleted) error = "No se pudo eliminar el producto";
        } catch (Exception e) {
            error = "Error al eliminar producto: " + e.getMessage();
        }

        return new ResponseDTO("Eliminar producto", null, error);
    }
}

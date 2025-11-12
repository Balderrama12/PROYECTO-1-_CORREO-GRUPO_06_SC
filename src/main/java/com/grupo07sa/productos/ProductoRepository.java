package com.grupo07sa.productos;

import java.util.List;

public interface ProductoRepository {

    List<ProductoDTO> getAllProductos();

    List<String[]> getAtrProductos(String[] atributos, String atrs);

    ProductoDTO findProducto(String id);

    ProductoDTO createProducto(String nombre, String descripcion, Double precio, Integer stock, String foto, Boolean estado, String categoria_id, String tienda_id);

    ProductoDTO updateProducto(ProductoDTO producto);

    boolean deleteProductoById(String id);
}

package com.grupo07sa.service;

import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.detalle_pedidos.DetallePedidoDTO;
import com.grupo07sa.detalle_pedidos.DetallePedidoRepositoryImpl;
import com.grupo07sa.productos.ProductoDTO;
import com.grupo07sa.productos.ProductoRepositoryImpl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DetallePedidoService {

    private final DetallePedidoRepositoryImpl repository;
    private final ProductoRepositoryImpl productoRepository;

    public DetallePedidoService() { 
        this.repository = new DetallePedidoRepositoryImpl(); 
        this.productoRepository = new ProductoRepositoryImpl(); 
    }

    public ResponseDTO all() {
        List<DetallePedidoDTO> lista = null;
        String error = null;
        try { lista = repository.getAllDetallePedidos(); }
        catch (Exception e) { error = "Error al obtener detalles de pedidos: " + e.getMessage(); }

        String title = "Lista de Detalle Pedidos";
        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][5];
            data[0] = new String[]{"ID", "CANTIDAD", "SUBTOTAL", "PEDIDO_ID", "PRODUCTO_ID"};
            for (int i = 0; i < lista.size(); i++) {
                DetallePedidoDTO d = lista.get(i);
                data[i + 1][0] = d.getId();
                data[i + 1][1] = d.getCantidad();
                data[i + 1][2] = d.getSubtotal();
                data[i + 1][3] = d.getPedidoId();
                data[i + 1][4] = d.getProductoId();
            }
        }
        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> lista = null;
        String error = null;
        try { lista = repository.getAtrDetallePedidos(atributos, atrs); }
        catch (Exception e) { error = "Error al obtener detalles pedidos: " + e.getMessage(); }

        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][atributos.length];
            for (int i = 0; i < atributos.length; i++) data[0][i] = atributos[i].toUpperCase();
            for (int i = 0; i < lista.size(); i++) System.arraycopy(lista.get(i), 0, data[i + 1], 0, atributos.length);
        }
        return new ResponseDTO("Lista de Detalles de Pedidos por Atributos", data, error);
    }

    public ResponseDTO find(String[][] atributosValor) {
        DetallePedidoDTO dto = new DetallePedidoDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);
        if (!dto.isValidId()) return new ResponseDTO("Buscar detalle pedido", null, "ID inválido para búsqueda");

        try { dto = repository.findDetallePedido(dto.getId()); }
        catch (Exception e) { error = "Error al buscar detalle pedido: " + e.getMessage(); dto = null; }

        return new ResponseDTO("Mostrar detalle pedido", dto != null ? dto.DetallePedidoToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor) {
        DetallePedidoDTO dto = new DetallePedidoDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);

        try {
            if (dto.isValidCreate()) {
                dto = repository.createDetallePedido(
                        Integer.parseInt(dto.getCantidad()),
                        Double.parseDouble(dto.getSubtotal()),
                        dto.getPedidoId(),
                        dto.getProductoId()
                );
            } else { error = "Datos inválidos para crear detalle pedido"; }
        } catch (Exception e) { error = "Error al crear detalle pedido: " + e.getMessage(); }

        return new ResponseDTO("Crear detalle pedido", dto.DetallePedidoToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor) {
        DetallePedidoDTO dtoRequest = new DetallePedidoDTO();
        String error = null;
        for (String[] av : atributosValor) dtoRequest.setAttribute(av[0], av[1]);
        if (!dtoRequest.isValidUpdate()) return new ResponseDTO("Actualizar detalle pedido", null, "Error de validación para actualización");

        try {
            DetallePedidoDTO dto = repository.findDetallePedido(dtoRequest.getId());
            if (dto == null) return new ResponseDTO("Actualizar detalle pedido", null, "Detalle pedido no encontrado");

            if (dtoRequest.getCantidad() != null) dto.setCantidad(dtoRequest.getCantidad());
            if (dtoRequest.getSubtotal() != null) dto.setSubtotal(dtoRequest.getSubtotal());
            if (dtoRequest.getPedidoId() != null) dto.setPedidoId(dtoRequest.getPedidoId());
            if (dtoRequest.getProductoId() != null) dto.setProductoId(dtoRequest.getProductoId());

            dto = repository.updateDetallePedido(dto);
            return new ResponseDTO("Actualizar detalle pedido", dto.DetallePedidoToMatriz(), error);

        } catch (Exception e) { error = "Error al actualizar detalle pedido: " + e.getMessage(); return new ResponseDTO("Actualizar detalle pedido", null, error); }
    }

    public ResponseDTO delete(String[][] atributosValor) {
        DetallePedidoDTO dto = new DetallePedidoDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);
        if (!dto.isValidId()) return new ResponseDTO("Eliminar detalle pedido", null, "ID inválido para eliminación");

        try {
            boolean deleted = repository.deleteDetallePedidoById(dto.getId());
            if (!deleted) error = "No se pudo eliminar detalle pedido";
        } catch (Exception e) { error = "Error al eliminar detalle pedido: " + e.getMessage(); }

        return new ResponseDTO("Eliminar detalle pedido", null, error);
    }
    
    public String[][] ventasPorProducto() {
        // 1. Obtener todos los detalles de pedidos
        List<DetallePedidoDTO> detalles = repository.getAllDetallePedidos();

        // 2. Agrupar por producto_id y sumar cantidades
        Map<String, Integer> totalPorProducto = new HashMap<>();
        for (DetallePedidoDTO d : detalles) {
            int cantidad = d.getCantidad() != null ? Integer.parseInt(d.getCantidad()) : 0;
            totalPorProducto.put(d.getProductoId(),
                    totalPorProducto.getOrDefault(d.getProductoId(), 0) + cantidad);
        }

        // 3. Crear la matriz para HTMLReportesEstadistica
        String[][] matriz = new String[totalPorProducto.size() + 1][2];
        matriz[0][0] = "Producto";
        matriz[0][1] = "Cantidad";

        int i = 1;
        for (Map.Entry<String, Integer> entry : totalPorProducto.entrySet()) {
            // Obtener nombre del producto desde ProductoRepository
            ProductoDTO producto = productoRepository.findProducto(entry.getKey());
            String nombre = producto != null ? producto.getNombre() : "Producto " + entry.getKey();

            matriz[i][0] = nombre;
            matriz[i][1] = String.valueOf(entry.getValue());
            i++;
        }

        return matriz;
    }
}


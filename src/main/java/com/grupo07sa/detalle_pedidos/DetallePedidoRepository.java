package com.grupo07sa.detalle_pedidos;

import java.util.List;

public interface DetallePedidoRepository {

    List<DetallePedidoDTO> getAllDetallePedidos();

    List<String[]> getAtrDetallePedidos(String[] atributos, String atrs);

    DetallePedidoDTO findDetallePedido(String id);

    DetallePedidoDTO createDetallePedido(int cantidad, double subtotal, String pedido_id, String producto_id);

    DetallePedidoDTO updateDetallePedido(DetallePedidoDTO detalle);

    boolean deleteDetallePedidoById(String id);
}

package com.grupo07sa.pedidos;

import java.util.List;

public interface PedidoRepository {

    List<PedidoDTO> getAllPedidos();

    List<String[]> getAtrPedidos(String[] atributos, String atrs);

    PedidoDTO findPedido(String id);

    PedidoDTO createPedido(String fecha, String hora, double total, String user_id, String tienda_id);

    PedidoDTO updatePedido(PedidoDTO pedido);

    boolean deletePedidoById(String id);
}

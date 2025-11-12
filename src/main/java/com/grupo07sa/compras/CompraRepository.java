package com.grupo07sa.compras;

import java.util.List;

public interface CompraRepository {

    List<CompraDTO> getAllCompras();

    List<String[]> getAtrCompras(String[] atributos, String atrs);

    CompraDTO findCompra(String id);

    CompraDTO createCompra(String fecha, String hora, String total, String detalle_pago_id, String user_id, String metodo_pago_id);

    CompraDTO updateCompra(CompraDTO compra);

    boolean deleteCompraById(String id);
}

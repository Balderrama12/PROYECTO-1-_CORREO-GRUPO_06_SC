package com.grupo07sa.pagos;

import java.util.List;

public interface PagoRepository {

    List<PagoDTO> getAllPagos();

    List<String[]> getAtrPagos(String[] atributos, String atrs);

    PagoDTO findPago(String id);

    PagoDTO createPago(String fecha, String hora, String monto, String tipo_pago, String pedido_id);

    PagoDTO updatePago(PagoDTO pago);

    boolean deletePagoById(String id);
}

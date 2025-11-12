package com.grupo07sa.detalle_pagos;

import java.util.List;

public interface DetallePagoRepository {

    List<DetallePagoDTO> getAllDetalles();

    List<String[]> getAtrDetalles(String[] atributos, String atrs);

    DetallePagoDTO findDetalle(String id);

    DetallePagoDTO createDetalle(String fecha, String hora, String monto, String saldo, String pago_id);

    DetallePagoDTO updateDetalle(DetallePagoDTO detalle);

    boolean deleteDetalleById(String id);
}

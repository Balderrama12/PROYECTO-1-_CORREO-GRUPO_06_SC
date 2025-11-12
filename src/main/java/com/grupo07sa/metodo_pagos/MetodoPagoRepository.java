package com.grupo07sa.metodo_pagos;

import java.util.List;

public interface MetodoPagoRepository {

    List<MetodoPagoDTO> getAllMetodosPago();

    List<String[]> getAtrMetodosPago(String[] atributos, String atrs);

    MetodoPagoDTO findMetodoPago(String id);

    MetodoPagoDTO createMetodoPago(String nombre, String descripcion);

    MetodoPagoDTO updateMetodoPago(MetodoPagoDTO metodoPago);

    boolean deleteMetodoPagoById(String id);
}


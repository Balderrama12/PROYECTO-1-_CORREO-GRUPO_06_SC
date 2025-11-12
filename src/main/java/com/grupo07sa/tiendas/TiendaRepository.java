package com.grupo07sa.tiendas;

import java.util.List;

public interface TiendaRepository {

    List<TiendaDTO> getAllTiendas();

    List<String[]> getAtrTiendas(String[] atributos, String atrs);

    TiendaDTO findTienda(String id);

    TiendaDTO createTienda(String nombre, String nit, String telefono, String ubicacion);

    TiendaDTO updateTienda(TiendaDTO tienda);

    boolean deleteTiendaById(String id);
}


package com.grupo07sa.envios;

import java.util.List;

public interface EnvioRepository {

    List<EnvioDTO> getAllEnvios();

    List<String[]> getAtrEnvios(String[] atributos, String atrs);

    EnvioDTO findEnvio(String id);

    EnvioDTO createEnvio(String direccion, String ciudad, String estado, String codigo_postal, String pedido_id);

    EnvioDTO updateEnvio(EnvioDTO envio);

    boolean deleteEnvioById(String id);
}

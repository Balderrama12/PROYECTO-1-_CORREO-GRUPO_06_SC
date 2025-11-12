package com.grupo07sa.service;

import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.envios.EnvioDTO;
import com.grupo07sa.envios.EnvioRepositoryImpl;
import java.util.List;

public class EnvioService {

    private final EnvioRepositoryImpl repository;

    public EnvioService() { this.repository = new EnvioRepositoryImpl(); }

    public ResponseDTO all() {
        List<EnvioDTO> lista = null;
        String error = null;
        try { lista = repository.getAllEnvios(); }
        catch (Exception e) { error = "Error al obtener envíos: " + e.getMessage(); }

        String title = "Lista de Envios";
        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][5];
            data[0] = new String[]{"ID", "DIRECCION", "CIUDAD", "ESTADO", "CODIGO_POSTAL", "PEDIDO_ID"};
            for (int i = 0; i < lista.size(); i++) {
                EnvioDTO e = lista.get(i);
                data[i + 1][0] = e.getId();
                data[i + 1][1] = e.getDireccion();
                data[i + 1][2] = e.getCiudad();
                data[i + 1][3] = e.getEstado();
                data[i + 1][4] = e.getCodigoPostal();
                data[i + 1][5] = e.getPedidoId();
            }
        }
        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> lista = null;
        String error = null;
        try { lista = repository.getAtrEnvios(atributos, atrs); }
        catch (Exception e) { error = "Error al obtener envíos: " + e.getMessage(); }

        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][atributos.length];
            for (int i = 0; i < atributos.length; i++) data[0][i] = atributos[i].toUpperCase();
            for (int i = 0; i < lista.size(); i++) System.arraycopy(lista.get(i), 0, data[i + 1], 0, atributos.length);
        }
        return new ResponseDTO("Lista de Envios por Atributos", data, error);
    }

    public ResponseDTO find(String[][] atributosValor) {
        EnvioDTO dto = new EnvioDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);
        if (!dto.isValidId()) return new ResponseDTO("Buscar envío", null, "ID inválido para búsqueda");

        try { dto = repository.findEnvio(dto.getId()); }
        catch (Exception e) { error = "Error al buscar envío: " + e.getMessage(); dto = null; }

        return new ResponseDTO("Mostrar envío", dto != null ? dto.EnvioToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor) {
        EnvioDTO dto = new EnvioDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);

        try {
            if (dto.isValidCreate()) {
                dto = repository.createEnvio(dto.getDireccion(), dto.getCiudad(), dto.getEstado(), dto.getCodigoPostal(), dto.getPedidoId());
            } else { error = "Datos inválidos para crear envío"; }
        } catch (Exception e) { error = "Error al crear envío: " + e.getMessage(); }

        return new ResponseDTO("Crear envío", dto.EnvioToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor) {
        EnvioDTO dtoRequest = new EnvioDTO();
        String error = null;
        for (String[] av : atributosValor) dtoRequest.setAttribute(av[0], av[1]);
        if (!dtoRequest.isValidUpdate()) return new ResponseDTO("Actualizar envío", null, "Error de validación para actualización");

        try {
            EnvioDTO dto = repository.findEnvio(dtoRequest.getId());
            if (dto == null) return new ResponseDTO("Actualizar envío", null, "Envío no encontrado");

            if (dtoRequest.getDireccion() != null) dto.setDireccion(dtoRequest.getDireccion());
            if (dtoRequest.getCiudad() != null) dto.setCiudad(dtoRequest.getCiudad());
             if (dtoRequest.getEstado() != null) dto.setEstado(dtoRequest.getEstado());
            if (dtoRequest.getCodigoPostal() != null) dto.setCodigoPostal(dtoRequest.getCodigoPostal());
            if (dtoRequest.getPedidoId() != null) dto.setPedidoId(dtoRequest.getPedidoId());

            dto = repository.updateEnvio(dto);
            return new ResponseDTO("Actualizar envío", dto.EnvioToMatriz(), error);

        } catch (Exception e) { error = "Error al actualizar envío: " + e.getMessage(); return new ResponseDTO("Actualizar envío", null, error); }
    }

    public ResponseDTO delete(String[][] atributosValor) {
        EnvioDTO dto = new EnvioDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);
        if (!dto.isValidId()) return new ResponseDTO("Eliminar envío", null, "ID inválido para eliminación");

        try {
            boolean deleted = repository.deleteEnvioById(dto.getId());
            if (!deleted) error = "No se pudo eliminar envío";
        } catch (Exception e) { error = "Error al eliminar envío: " + e.getMessage(); }

        return new ResponseDTO("Eliminar envío", null, error);
    }
}


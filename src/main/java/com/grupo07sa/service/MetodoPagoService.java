package com.grupo07sa.service;

import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.metodo_pagos.MetodoPagoDTO;
import com.grupo07sa.metodo_pagos.MetodoPagoRepositoryImpl;
import java.util.List;

public class MetodoPagoService {

    private final MetodoPagoRepositoryImpl metodoPagoRepository;

    public MetodoPagoService() {
        this.metodoPagoRepository = new MetodoPagoRepositoryImpl();
    }

    public ResponseDTO all() {
        List<MetodoPagoDTO> lista = null;
        String error = null;
        try { lista = metodoPagoRepository.getAllMetodosPago(); }
        catch (Exception e) { error = "Error al obtener métodos de pago: " + e.getMessage(); }

        String title = "Lista de Métodos de Pago";
        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][3];
            data[0] = new String[]{"ID","NOMBRE","DESCRIPCION"};
            for (int i = 0; i < lista.size(); i++) {
                MetodoPagoDTO m = lista.get(i);
                data[i+1][0] = m.getId();
                data[i+1][1] = m.getNombre();
                data[i+1][2] = m.getDescripcion();
            }
        }
        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> lista = null;
        String error = null;
        try { lista = metodoPagoRepository.getAtrMetodosPago(atributos, atrs); }
        catch (Exception e) { error = "Error al obtener métodos de pago: " + e.getMessage(); }

        String title = "Lista de Métodos de Pago por Atributos";
        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][atributos.length];
            for (int i = 0; i < atributos.length; i++) data[0][i] = atributos[i].toUpperCase();
            for (int i = 0; i < lista.size(); i++) System.arraycopy(lista.get(i), 0, data[i+1], 0, atributos.length);
        }
        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO find(String[][] atributosValor) {
        MetodoPagoDTO dto = new MetodoPagoDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);
        if (!dto.isValidId()) return new ResponseDTO("Buscar método de pago", null, "ID inválido para búsqueda");

        try { dto = metodoPagoRepository.findMetodoPago(dto.getId()); }
        catch (Exception e) { error = "Error al buscar método de pago: " + e.getMessage(); dto = null; }

        return new ResponseDTO("Mostrar método de pago", dto != null ? dto.MetodoPagoToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor) {
        MetodoPagoDTO dto = new MetodoPagoDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);

        try {
            if (dto.isValidCreate()) {
                dto = metodoPagoRepository.createMetodoPago(dto.getNombre(), dto.getDescripcion());
            } else { error = "Datos inválidos para crear método de pago"; }
        } catch (Exception e) { error = "Error al crear método de pago: " + e.getMessage(); }

        return new ResponseDTO("Crear método de pago", dto.MetodoPagoToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor) {
        MetodoPagoDTO dtoRequest = new MetodoPagoDTO();
        String error = null;
        for (String[] av : atributosValor) dtoRequest.setAttribute(av[0], av[1]);

        if (!dtoRequest.isValidUpdate()) return new ResponseDTO("Actualizar método de pago", null, "Error de validación para actualización");

        try {
            MetodoPagoDTO dto = metodoPagoRepository.findMetodoPago(dtoRequest.getId());
            if (dto == null) return new ResponseDTO("Actualizar método de pago", null, "Método de pago no encontrado");

            if (dtoRequest.getNombre() != null) dto.setNombre(dtoRequest.getNombre());
            if (dtoRequest.getDescripcion() != null) dto.setDescripcion(dtoRequest.getDescripcion());

            dto = metodoPagoRepository.updateMetodoPago(dto);
            return new ResponseDTO("Actualizar método de pago", dto.MetodoPagoToMatriz(), error);

        } catch (Exception e) { error = "Error al actualizar método de pago: " + e.getMessage(); return new ResponseDTO("Actualizar método de pago", null, error); }
    }

    public ResponseDTO delete(String[][] atributosValor) {
        MetodoPagoDTO dto = new MetodoPagoDTO();
        String error = null;
        for (String[] av : atributosValor) dto.setAttribute(av[0], av[1]);

        if (!dto.isValidId()) return new ResponseDTO("Eliminar método de pago", null, "ID inválido para eliminación");

        try {
            boolean deleted = metodoPagoRepository.deleteMetodoPagoById(dto.getId());
            if (!deleted) error = "No se pudo eliminar el método de pago";
        } catch (Exception e) { error = "Error al eliminar método de pago: " + e.getMessage(); }

        return new ResponseDTO("Eliminar método de pago", null, error);
    }
}

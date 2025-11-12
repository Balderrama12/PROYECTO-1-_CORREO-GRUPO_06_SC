package com.grupo07sa.service;

import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.tiendas.TiendaDTO;
import com.grupo07sa.tiendas.TiendaRepositoryImpl;
import java.util.List;

public class TiendaService {

    private final TiendaRepositoryImpl tiendaRepository;

    public TiendaService() { this.tiendaRepository = new TiendaRepositoryImpl(); }

    public ResponseDTO all() {
        List<TiendaDTO> tiendas = null;
        String error = null;

        try { tiendas = tiendaRepository.getAllTiendas(); }
        catch (Exception e) { error = "Error al obtener las tiendas: " + e.getMessage(); }

        String title = "Lista de Tiendas";
        String[][] data = null;

        if (tiendas != null) {
            data = new String[tiendas.size() + 1][5];
            data[0] = new String[]{"ID", "NOMBRE", "NIT", "TELEFONO", "UBICACION"};

            for (int i = 0; i < tiendas.size(); i++) {
                TiendaDTO t = tiendas.get(i);
                data[i + 1][0] = t.getId();
                data[i + 1][1] = t.getNombre();
                data[i + 1][2] = t.getNit();
                data[i + 1][3] = t.getTelefono();
                data[i + 1][4] = t.getUbicacion();
            }
        }

        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> tiendas = null;
        String error = null;

        try { tiendas = tiendaRepository.getAtrTiendas(atributos, atrs); }
        catch (Exception e) { error = "Error al obtener tiendas: " + e.getMessage(); }

        String title = "Lista de Tiendas por Atributos";
        String[][] data = null;

        if (tiendas != null) {
            data = new String[tiendas.size() + 1][atributos.length];
            for (int i = 0; i < atributos.length; i++) data[0][i] = atributos[i].toUpperCase();

            for (int i = 0; i < tiendas.size(); i++)
                System.arraycopy(tiendas.get(i), 0, data[i + 1], 0, atributos.length);
        }

        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO find(String[][] atributosValor) {
        TiendaDTO tienda = new TiendaDTO();
        String error = null;

        for (String[] atrVal : atributosValor) tienda.setAttribute(atrVal[0], atrVal[1]);

        if (!tienda.isValidId()) {
            error = "ID inválido para búsqueda";
            return new ResponseDTO("Buscar tienda", null, error);
        }

        try { tienda = tiendaRepository.findTienda(tienda.getId()); }
        catch (Exception e) { error = "Error al buscar tienda: " + e.getMessage(); tienda = null; }

        return new ResponseDTO("Mostrar tienda", tienda != null ? tienda.TiendaToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor) {
        TiendaDTO tienda = new TiendaDTO();
        String error = null;

        for (String[] atrVal : atributosValor) tienda.setAttribute(atrVal[0], atrVal[1]);

        try {
            if (tienda.isValidCreate()) {
                tienda = tiendaRepository.createTienda(tienda.getNombre(), tienda.getNit(), tienda.getTelefono(), tienda.getUbicacion());
            } else { error = "Datos inválidos para crear tienda"; }
        } catch (Exception e) { error = "Error al crear tienda: " + e.getMessage(); }

        return new ResponseDTO("Crear tienda", tienda.TiendaToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor) {
        String error = null;
        TiendaDTO tiendaRequest = new TiendaDTO();

        for (String[] atrVal : atributosValor) tiendaRequest.setAttribute(atrVal[0], atrVal[1]);

        if (!tiendaRequest.isValidUpdate()) {
            error = "Error de validación para actualización";
            return new ResponseDTO("Actualizar tienda", null, error);
        }

        try {
            TiendaDTO tienda = tiendaRepository.findTienda(tiendaRequest.getId());
            if (tienda == null) { error = "Tienda no encontrada"; return new ResponseDTO("Actualizar tienda", null, error); }

            if (tiendaRequest.getNombre() != null) tienda.setNombre(tiendaRequest.getNombre());
            if (tiendaRequest.getNit() != null) tienda.setNit(tiendaRequest.getNit());
            if (tiendaRequest.getTelefono() != null) tienda.setTelefono(tiendaRequest.getTelefono());
            if (tiendaRequest.getUbicacion() != null) tienda.setUbicacion(tiendaRequest.getUbicacion());

            tienda = tiendaRepository.updateTienda(tienda);
            return new ResponseDTO("Actualizar tienda", tienda.TiendaToMatriz(), error);

        } catch (Exception e) { error = "Error al actualizar tienda: " + e.getMessage(); return new ResponseDTO("Actualizar tienda", null, error); }
    }

    public ResponseDTO delete(String[][] atributosValor) {
        String error = null;
        TiendaDTO tienda = new TiendaDTO();

        for (String[] atrVal : atributosValor) tienda.setAttribute(atrVal[0], atrVal[1]);

        if (!tienda.isValidId()) { error = "ID inválido para eliminación"; return new ResponseDTO("Eliminar tienda", null, error); }

        try {
            boolean deleted = tiendaRepository.deleteTiendaById(tienda.getId());
            if (!deleted) error = "No se pudo eliminar la tienda";
        } catch (Exception e) { error = "Error al eliminar tienda: " + e.getMessage(); }

        return new ResponseDTO("Eliminar tienda", null, error);
    }
}


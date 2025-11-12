package com.grupo07sa.service;

import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.pagos.PagoDTO;
import com.grupo07sa.pagos.PagoRepositoryImpl;
import java.util.List;

public class PagoService {

    private final PagoRepositoryImpl repository;

    public PagoService() { this.repository = new PagoRepositoryImpl(); }

    public ResponseDTO all() {
        List<PagoDTO> lista = null;
        String error = null;
        try { lista = repository.getAllPagos(); }
        catch (Exception e) { error = "Error al obtener pagos: " + e.getMessage(); }

        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][6];
            data[0] = new String[]{"ID","FECHA","HORA","MONTO","TIPO_PAGO","PEDIDO_ID"};
            for (int i = 0; i < lista.size(); i++) {
                PagoDTO p = lista.get(i);
                data[i+1][0] = p.getId();
                data[i+1][1] = p.getFecha();
                data[i+1][2] = p.getHora();
                data[i+1][3] = p.getMonto();
                data[i+1][4] = p.getTipoPago();
                data[i+1][5] = p.getPedidoId();
            }
        }
        return new ResponseDTO("Lista de Pagos", data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> lista = null;
        String error = null;
        try { lista = repository.getAtrPagos(atributos, atrs); }
        catch (Exception e) { error = "Error al obtener pagos: " + e.getMessage(); }

        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][atributos.length];
            for (int i=0;i<atributos.length;i++) data[0][i] = atributos[i].toUpperCase();
            for (int i=0;i<lista.size();i++) System.arraycopy(lista.get(i), 0, data[i+1], 0, atributos.length);
        }
        return new ResponseDTO("Lista de Pagos por Atributos", data, error);
    }

    public ResponseDTO find(String[][] atributosValor) {
        PagoDTO dto = new PagoDTO();
        String error = null;
        for(String[] av : atributosValor) dto.setAttribute(av[0], av[1]);
        if (!dto.isValidId()) return new ResponseDTO("Buscar pago", null, "ID inválido para búsqueda");

        try { dto = repository.findPago(dto.getId()); }
        catch(Exception e){ error = "Error al buscar pago: "+e.getMessage(); dto=null; }

        return new ResponseDTO("Mostrar pago", dto != null ? dto.PagoToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor) {
        PagoDTO dto = new PagoDTO();
        String error = null;
        for(String[] av : atributosValor) dto.setAttribute(av[0], av[1]);

        try {
            if(dto.isValidCreate()) dto = repository.createPago(dto.getFecha(), dto.getHora(), dto.getMonto(), dto.getTipoPago(), dto.getPedidoId());
            else error = "Datos inválidos para crear pago";
        } catch(Exception e){ error = "Error al crear pago: "+e.getMessage(); }

        return new ResponseDTO("Crear pago", dto.PagoToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor) {
        PagoDTO dtoReq = new PagoDTO();
        String error = null;
        for(String[] av : atributosValor) dtoReq.setAttribute(av[0], av[1]);
        if(!dtoReq.isValidUpdate()) return new ResponseDTO("Actualizar pago", null, "Error de validación para actualización");

        try {
            PagoDTO dto = repository.findPago(dtoReq.getId());
            if(dto==null) return new ResponseDTO("Actualizar pago", null, "Pago no encontrado");

            if(dtoReq.getFecha()!=null) dto.setFecha(dtoReq.getFecha());
            if(dtoReq.getHora()!=null) dto.setHora(dtoReq.getHora());
            if(dtoReq.getMonto()!=null) dto.setMonto(dtoReq.getMonto());
            if(dtoReq.getTipoPago()!=null) dto.setTipoPago(dtoReq.getTipoPago());
            if(dtoReq.getPedidoId()!=null) dto.setPedidoId(dtoReq.getPedidoId());

            dto = repository.updatePago(dto);
            return new ResponseDTO("Actualizar pago", dto.PagoToMatriz(), error);

        } catch(Exception e){ error="Error al actualizar pago: "+e.getMessage(); return new ResponseDTO("Actualizar pago", null, error); }
    }

    public ResponseDTO delete(String[][] atributosValor) {
        PagoDTO dto = new PagoDTO();
        String error = null;
        for(String[] av : atributosValor) dto.setAttribute(av[0], av[1]);
        if(!dto.isValidId()) return new ResponseDTO("Eliminar pago", null, "ID inválido para eliminación");

        try {
            boolean deleted = repository.deletePagoById(dto.getId());
            if(!deleted) error="No se pudo eliminar pago";
        } catch(Exception e){ error="Error al eliminar pago: "+e.getMessage(); }

        return new ResponseDTO("Eliminar pago", null, error);
    }
}

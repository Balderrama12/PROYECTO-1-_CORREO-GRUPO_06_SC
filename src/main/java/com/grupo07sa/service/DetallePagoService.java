package com.grupo07sa.service;

import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.detalle_pagos.DetallePagoDTO;
import com.grupo07sa.detalle_pagos.DetallePagoRepositoryImpl;
import java.util.List;

public class DetallePagoService {

    private final DetallePagoRepositoryImpl repository;

    public DetallePagoService() { this.repository = new DetallePagoRepositoryImpl(); }

    public ResponseDTO all() {
        List<DetallePagoDTO> lista = null;
        String error = null;
        try { lista = repository.getAllDetalles(); }
        catch(Exception e){ error="Error al obtener detalles: "+e.getMessage(); }

        String[][] data = null;
        if(lista!=null){
            data = new String[lista.size()+1][6];
            data[0] = new String[]{"ID","FECHA","HORA","MONTO","SALDO","PAGO_ID"};
            for(int i=0;i<lista.size();i++){
                DetallePagoDTO d = lista.get(i);
                data[i+1][0]=d.getId();
                data[i+1][1]=d.getFecha();
                data[i+1][2]=d.getHora();
                data[i+1][3]=d.getMonto();
                data[i+1][4]=d.getSaldo();
                data[i+1][5]=d.getPagoId();
            }
        }
        return new ResponseDTO("Lista de Detalles de Pago",data,error);
    }

    public ResponseDTO listAtr(String[] atributos,String atrs){
        List<String[]> lista=null;
        String error=null;
        try{ lista=repository.getAtrDetalles(atributos,atrs); }
        catch(Exception e){ error="Error al obtener detalles: "+e.getMessage(); }

        String[][] data = null;
        if(lista!=null){
            data = new String[lista.size()+1][atributos.length];
            for(int i=0;i<atributos.length;i++) data[0][i]=atributos[i].toUpperCase();
            for(int i=0;i<lista.size();i++) System.arraycopy(lista.get(i),0,data[i+1],0,atributos.length);
        }
        return new ResponseDTO("Lista de Detalles por Atributos",data,error);
    }

    public ResponseDTO find(String[][] atributosValor){
        DetallePagoDTO dto = new DetallePagoDTO();
        String error=null;
        for(String[] av : atributosValor) dto.setAttribute(av[0],av[1]);
        if(!dto.isValidId()) return new ResponseDTO("Buscar detalle",null,"ID inválido para búsqueda");

        try{ dto=repository.findDetalle(dto.getId()); }
        catch(Exception e){ error="Error al buscar detalle: "+e.getMessage(); dto=null; }

        return new ResponseDTO("Mostrar detalle", dto!=null?dto.DetallePagoToMatriz():null,error);
    }

    public ResponseDTO create(String[][] atributosValor){
        DetallePagoDTO dto=new DetallePagoDTO();
        String error=null;
        for(String[] av:atributosValor) dto.setAttribute(av[0],av[1]);

        try{
            if(dto.isValidCreate()) dto=repository.createDetalle(dto.getFecha(),dto.getHora(),dto.getMonto(),dto.getSaldo(),dto.getPagoId());
            else error="Datos inválidos para crear detalle";
        } catch(Exception e){ error="Error al crear detalle: "+e.getMessage(); }

        return new ResponseDTO("Crear detalle",dto.DetallePagoToMatriz(),error);
    }

    public ResponseDTO update(String[][] atributosValor){
        DetallePagoDTO dtoReq=new DetallePagoDTO();
        String error=null;
        for(String[] av:atributosValor) dtoReq.setAttribute(av[0],av[1]);
        if(!dtoReq.isValidUpdate()) return new ResponseDTO("Actualizar detalle",null,"Error de validación para actualización");

        try{
            DetallePagoDTO dto=repository.findDetalle(dtoReq.getId());
            if(dto==null) return new ResponseDTO("Actualizar detalle",null,"Detalle no encontrado");

            if(dtoReq.getFecha()!=null) dto.setFecha(dtoReq.getFecha());
            if(dtoReq.getHora()!=null) dto.setHora(dtoReq.getHora());
            if(dtoReq.getMonto()!=null) dto.setMonto(dtoReq.getMonto());
            if(dtoReq.getSaldo()!=null) dto.setSaldo(dtoReq.getSaldo());
            if(dtoReq.getPagoId()!=null) dto.setPagoId(dtoReq.getPagoId());

            dto=repository.updateDetalle(dto);
            return new ResponseDTO("Actualizar detalle",dto.DetallePagoToMatriz(),error);
        } catch(Exception e){ error="Error al actualizar detalle: "+e.getMessage(); return new ResponseDTO("Actualizar detalle",null,error);}
    }

    public ResponseDTO delete(String[][] atributosValor){
        DetallePagoDTO dto=new DetallePagoDTO();
        String error=null;
        for(String[] av:atributosValor) dto.setAttribute(av[0],av[1]);
        if(!dto.isValidId()) return new ResponseDTO("Eliminar detalle",null,"ID inválido para eliminación");

        try{
            boolean deleted=repository.deleteDetalleById(dto.getId());
            if(!deleted) error="No se pudo eliminar detalle";
        } catch(Exception e){ error="Error al eliminar detalle: "+e.getMessage(); }

        return new ResponseDTO("Eliminar detalle",null,error);
    }
}


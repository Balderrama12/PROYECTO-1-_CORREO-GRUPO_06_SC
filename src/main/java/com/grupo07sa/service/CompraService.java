package com.grupo07sa.service;

import com.grupo07sa.compras.CompraDTO;
import com.grupo07sa.compras.CompraRepositoryImpl;
import com.grupo07sa.dato.ResponseDTO;
import java.util.List;

public class CompraService {

    private final CompraRepositoryImpl compraRepository;

    public CompraService() {
        this.compraRepository = new CompraRepositoryImpl();
    }

    public ResponseDTO all() {
        List<CompraDTO> compras = null;
        String error = null;

        try {
            compras = compraRepository.getAllCompras();
        } catch (Exception e) {
            error = "Error al obtener las compras: " + e.getMessage();
        }

        String title = "Lista de Compras";
        String[][] data = null;

        if(compras != null) {
            data = new String[compras.size()+1][7];
            data[0] = new String[] {"ID","FECHA","HORA","TOTAL","DETALLE_PAGO_ID","USER_ID","METODO_PAGO_ID"};
            for(int i=0; i<compras.size(); i++){
                CompraDTO c = compras.get(i);
                data[i+1][0] = c.getId();
                data[i+1][1] = c.getFecha();
                data[i+1][2] = c.getHora();
                data[i+1][3] = c.getTotal();
                data[i+1][4] = c.getDetallePagoId();
                data[i+1][5] = c.getUserId();
                data[i+1][6] = c.getMetodoPagoId();
            }
        }

        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> compras = null;
        String error = null;
        try {
            compras = compraRepository.getAtrCompras(atributos, atrs);
        } catch(Exception e) {
            error = "Error al obtener compras: " + e.getMessage();
        }

        String title = "Lista de Compras por Atributos";
        String[][] data = null;

        if(compras != null) {
            data = new String[compras.size()+1][atributos.length];
            for(int i=0; i<atributos.length; i++) data[0][i] = atributos[i].toUpperCase();
            for(int i=0; i<compras.size(); i++) System.arraycopy(compras.get(i),0,data[i+1],0,atributos.length);
        }

        return new ResponseDTO(title,data,error);
    }

    public ResponseDTO find(String[][] atributosValor){
        CompraDTO compra = new CompraDTO();
        String error = null;
        for(String[] atrVal : atributosValor) compra.setAttribute(atrVal[0], atrVal[1]);

        if(!compra.isValidId()){
            error = "ID inválido para búsqueda";
            return new ResponseDTO("Buscar compra", null, error);
        }

        try{
            compra = compraRepository.findCompra(compra.getId());
        } catch(Exception e){
            error = "Error al buscar compra: " + e.getMessage();
            compra = null;
        }

        return new ResponseDTO("Mostrar compra", compra != null ? compra.CompraToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor){
        CompraDTO compra = new CompraDTO();
        String error = null;
        for(String[] atrVal : atributosValor) compra.setAttribute(atrVal[0], atrVal[1]);

        try{
            if(compra.isValidCreate()){
                compra = compraRepository.createCompra(
                        compra.getFecha(),
                        compra.getHora(),
                        compra.getTotal(),
                        compra.getDetallePagoId(),
                        compra.getUserId(),
                        compra.getMetodoPagoId()
                );
            } else error = "Datos inválidos para crear compra";
        } catch(Exception e){ error = "Error al crear compra: " + e.getMessage(); }

        return new ResponseDTO("Crear compra", compra.CompraToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor){
        String error = null;
        CompraDTO compraRequest = new CompraDTO();
        for(String[] atrVal : atributosValor) compraRequest.setAttribute(atrVal[0], atrVal[1]);

        if(!compraRequest.isValidUpdate()){
            error = "Error de validación para actualización";
            return new ResponseDTO("Actualizar compra", null, error);
        }

        try{
            CompraDTO compra = compraRepository.findCompra(compraRequest.getId());
            if(compra == null){
                error = "Compra no encontrada";
                return new ResponseDTO("Actualizar compra", null, error);
            }

            if(compraRequest.getFecha() != null) compra.setFecha(compraRequest.getFecha());
            if(compraRequest.getHora() != null) compra.setHora(compraRequest.getHora());
            if(compraRequest.getTotal() != null) compra.setTotal(compraRequest.getTotal());
            if(compraRequest.getDetallePagoId() != null) compra.setDetallePagoId(compraRequest.getDetallePagoId());
            if(compraRequest.getUserId() != null) compra.setUserId(compraRequest.getUserId());
            if(compraRequest.getMetodoPagoId() != null) compra.setMetodoPagoId(compraRequest.getMetodoPagoId());

            compra = compraRepository.updateCompra(compra);
            return new ResponseDTO("Actualizar compra", compra.CompraToMatriz(), error);

        } catch(Exception e){
            error = "Error al actualizar compra: " + e.getMessage();
            return new ResponseDTO("Actualizar compra", null, error);
        }
    }

    public ResponseDTO delete(String[][] atributosValor){
        String error = null;
        CompraDTO compra = new CompraDTO();
        for(String[] atrVal : atributosValor) compra.setAttribute(atrVal[0], atrVal[1]);

        if(!compra.isValidId()){
            error = "ID inválido para eliminación";
            return new ResponseDTO("Eliminar compra", null, error);
        }

        try{
            boolean deleted = compraRepository.deleteCompraById(compra.getId());
            if(!deleted) error = "No se pudo eliminar la compra";
        } catch(Exception e){ error = "Error al eliminar compra: " + e.getMessage(); }

        return new ResponseDTO("Eliminar compra", null, error);
    }
}

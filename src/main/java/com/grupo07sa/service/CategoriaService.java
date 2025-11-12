package com.grupo07sa.service;

import com.grupo07sa.categorias.CategoriaDTO;
import com.grupo07sa.categorias.CategoriaRepositoryImpl;
import com.grupo07sa.dato.ResponseDTO;

import java.util.List;

public class CategoriaService {

    private final CategoriaRepositoryImpl categoriaRepository;

    public CategoriaService() {
        this.categoriaRepository = new CategoriaRepositoryImpl();
    }

    public ResponseDTO all() {
        List<CategoriaDTO> categorias = null;
        String error = null;

        try {
            categorias = categoriaRepository.getAllCategorias();
        } catch (Exception e) {
            error = "Error al obtener las categorías: " + e.getMessage();
        }

        String title = "Lista de Categorías";
        String[][] data = null;

        if (categorias != null) {
            data = new String[categorias.size() + 1][3];
            data[0] = new String[]{"ID", "NOMBRE", "DESCRIPCION"};

            for (int i = 0; i < categorias.size(); i++) {
                CategoriaDTO c = categorias.get(i);
                data[i + 1][0] = c.getId();
                data[i + 1][1] = c.getNombre();
                data[i + 1][2] = c.getDescripcion();
            }
        }

        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> categorias = null;
        String error = null;

        try {
            categorias = categoriaRepository.getAtrCategorias(atributos, atrs);
        } catch (Exception e) {
            error = "Error al obtener categorías: " + e.getMessage();
        }

        String title = "Lista de Categorías por Atributos";
        String[][] data = null;

        if (categorias != null) {
            data = new String[categorias.size() + 1][atributos.length];
            for (int i = 0; i < atributos.length; i++) data[0][i] = atributos[i].toUpperCase();
            for (int i = 0; i < categorias.size(); i++) System.arraycopy(categorias.get(i), 0, data[i + 1], 0, atributos.length);
        }

        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO find(String[][] atributosValor) {
        CategoriaDTO categoria = new CategoriaDTO();
        String error = null;

        for (String[] atrVal : atributosValor) categoria.setAttribute(atrVal[0], atrVal[1]);

        if (!categoria.isValidId()) {
            error = "ID inválido para búsqueda";
            return new ResponseDTO("Buscar categoría", null, error);
        }

        try {
            categoria = categoriaRepository.findCategoria(categoria.getId());
        } catch (Exception e) {
            error = "Error al buscar categoría: " + e.getMessage();
            categoria = null;
        }

        return new ResponseDTO("Mostrar categoría", categoria != null ? categoria.CategoriaToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor) {
        CategoriaDTO categoria = new CategoriaDTO();
        String error = null;

        for (String[] atrVal : atributosValor) categoria.setAttribute(atrVal[0], atrVal[1]);

        try {
            if (categoria.isValidCreate()) {
                categoria = categoriaRepository.createCategoria(categoria.getNombre(), categoria.getDescripcion());
            } else {
                error = "Datos inválidos para crear categoría";
            }
        } catch (Exception e) {
            error = "Error al crear categoría: " + e.getMessage();
        }

        return new ResponseDTO("Crear categoría", categoria.CategoriaToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor) {
        String error = null;
        CategoriaDTO categoriaRequest = new CategoriaDTO();

        for (String[] atrVal : atributosValor) categoriaRequest.setAttribute(atrVal[0], atrVal[1]);

        if (!categoriaRequest.isValidUpdate()) {
            error = "Error de validación para actualización";
            return new ResponseDTO("Actualizar categoría", null, error);
        }

        try {
            CategoriaDTO categoria = categoriaRepository.findCategoria(categoriaRequest.getId());
            if (categoria == null) {
                error = "Categoría no encontrada";
                return new ResponseDTO("Actualizar categoría", null, error);
            }

            if (categoriaRequest.getNombre() != null) categoria.setNombre(categoriaRequest.getNombre());
            if (categoriaRequest.getDescripcion() != null) categoria.setDescripcion(categoriaRequest.getDescripcion());

            categoria = categoriaRepository.updateCategoria(categoria);
            return new ResponseDTO("Actualizar categoría", categoria.CategoriaToMatriz(), error);

        } catch (Exception e) {
            error = "Error al actualizar categoría: " + e.getMessage();
            return new ResponseDTO("Actualizar categoría", null, error);
        }
    }

    public ResponseDTO delete(String[][] atributosValor) {
        String error = null;
        CategoriaDTO categoria = new CategoriaDTO();

        for (String[] atrVal : atributosValor) categoria.setAttribute(atrVal[0], atrVal[1]);

        if (!categoria.isValidId()) {
            error = "ID inválido para eliminación";
            return new ResponseDTO("Eliminar categoría", null, error);
        }

        try {
            boolean deleted = categoriaRepository.deleteCategoriaById(categoria.getId());
            if (!deleted) error = "No se pudo eliminar la categoría";
        } catch (Exception e) {
            error = "Error al eliminar categoría: " + e.getMessage();
        }

        return new ResponseDTO("Eliminar categoría", null, error);
    }
}

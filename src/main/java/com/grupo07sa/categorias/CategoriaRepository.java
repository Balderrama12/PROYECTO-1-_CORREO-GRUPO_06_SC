package com.grupo07sa.categorias;

import java.util.List;

public interface CategoriaRepository {

    List<CategoriaDTO> getAllCategorias();

    List<String[]> getAtrCategorias(String[] atributos, String atrs);

    CategoriaDTO findCategoria(String id);

    CategoriaDTO createCategoria(String nombre, String descripcion);

    CategoriaDTO updateCategoria(CategoriaDTO categoria);

    boolean deleteCategoriaById(String id);
}

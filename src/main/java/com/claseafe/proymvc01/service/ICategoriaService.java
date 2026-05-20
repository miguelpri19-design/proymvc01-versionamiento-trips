package com.claseafe.proymvc01.service;

import com.claseafe.proymvc01.model.Categoria;

import java.util.List;

public interface ICategoriaService {

    List<Categoria> buscarTodas();

    Categoria buscarPorId(Integer id);

    void guardar(Categoria categoria);

    void eliminar(Integer id);
}

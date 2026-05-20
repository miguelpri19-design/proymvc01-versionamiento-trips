package com.claseafe.proymvc01.service;

import com.claseafe.proymvc01.model.Trip;

import java.util.List;

public interface ITripService {

    List<Trip> buscarTodos();

    Trip buscarPorId(Integer id);

    void guardar(Trip trip);

    void eliminar(Integer id);
}

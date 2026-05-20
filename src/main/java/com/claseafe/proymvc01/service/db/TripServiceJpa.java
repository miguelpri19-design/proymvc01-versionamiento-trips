package com.claseafe.proymvc01.service.db;

import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.repository.TripRepository;
import com.claseafe.proymvc01.service.ITripService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
public class TripServiceJpa implements ITripService {

    private final TripRepository tripRepository;

    public TripServiceJpa(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    @Override
    public List<Trip> buscarTodos() {
        return tripRepository.findAll();
    }

    @Override
    public Trip buscarPorId(Integer id) {
        return tripRepository.findById(id).orElse(null);
    }

    @Override
    public void guardar(Trip trip) {
        tripRepository.save(trip);
    }

    @Override
    public void eliminar(Integer id) {
        tripRepository.deleteById(id);
    }
}

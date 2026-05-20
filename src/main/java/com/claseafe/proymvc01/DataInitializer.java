package com.claseafe.proymvc01;

import com.claseafe.proymvc01.model.Categoria;
import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.repository.CategoriaRepository;
import com.claseafe.proymvc01.repository.TripRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final TripRepository tripRepository;

    public DataInitializer(CategoriaRepository categoriaRepository, TripRepository tripRepository) {
        this.categoriaRepository = categoriaRepository;
        this.tripRepository = tripRepository;
    }

    @Override
    public void run(String... args) {
        if (categoriaRepository.count() > 0) {
            return;
        }

        Categoria playa = categoriaRepository.save(new Categoria("En la Playa", "Actividades cerca del mar."));
        Categoria ciudad = categoriaRepository.save(new Categoria("En la Ciudad", "Recorridos urbanos y culturales."));
        Categoria volcanes = categoriaRepository.save(new Categoria("Volcanes", "Caminatas y naturaleza."));

        tripRepository.saveAll(List.of(
                new Trip(
                        "Caminatas en la playa",
                        "Caminata al atardecer con la familia",
                        "<p>Detalles mas especificos del trip.</p><ul><li>Salida por la tarde</li><li>Ambiente familiar</li></ul>",
                        20.0,
                        LocalDate.of(2022, 11, 12),
                        true,
                        "trip01.png",
                        playa),
                new Trip(
                        "Playa El Tunco",
                        "Surf y comida local",
                        "<p>Visita a una de las playas mas conocidas de El Salvador.</p>",
                        35.0,
                        LocalDate.of(2022, 11, 12),
                        false,
                        "trip02.png",
                        playa),
                new Trip(
                        "Caminata en la ciudad",
                        "Recorrido por puntos historicos",
                        "<p>Tour guiado por lugares representativos de la ciudad.</p>",
                        15.0,
                        LocalDate.of(2022, 11, 12),
                        false,
                        "tirp03.png",
                        ciudad),
                new Trip(
                        "Volcan de Santa Ana",
                        "Caminata hacia el crater",
                        "<p>Experiencia natural con vistas panoramicas.</p>",
                        25.0,
                        LocalDate.of(2022, 11, 12),
                        true,
                        "no-image.png",
                        volcanes)));
    }
}

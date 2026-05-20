package com.claseafe.proymvc01.controller;

import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.service.ICategoriaService;
import com.claseafe.proymvc01.service.ITripService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/trips")
public class TripController {

    private final ITripService tripService;
    private final ICategoriaService categoriaService;

    public TripController(ITripService tripService, ICategoriaService categoriaService) {
        this.tripService = tripService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("trips", tripService.buscarTodos());
        return "trips/lista";
    }

    @GetMapping("/crear")
    public String crear(Model model) {
        model.addAttribute("trip", new Trip());
        model.addAttribute("categorias", categoriaService.buscarTodas());
        return "trips/formTrip";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
        Trip trip = tripService.buscarPorId(id);
        if (trip == null) {
            attributes.addFlashAttribute("mensaje", "El trip no existe.");
            return "redirect:/trips";
        }
        model.addAttribute("trip", trip);
        model.addAttribute("categorias", categoriaService.buscarTodas());
        return "trips/formTrip";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Trip trip, RedirectAttributes attributes) {
        if (trip.getImagen() == null || trip.getImagen().isBlank()) {
            trip.setImagen("no-image.png");
        }
        tripService.guardar(trip);
        attributes.addFlashAttribute("mensaje", "Trip guardado correctamente.");
        return "redirect:/trips";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes attributes) {
        tripService.eliminar(id);
        attributes.addFlashAttribute("mensaje", "Trip eliminado correctamente.");
        return "redirect:/trips";
    }
}

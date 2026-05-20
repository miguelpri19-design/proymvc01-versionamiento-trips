package com.claseafe.proymvc01.controller;

import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.service.ITripService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {

    private final ITripService tripService;

    public HomeController(ITripService tripService) {
        this.tripService = tripService;
    }

    @GetMapping({ "/", "/home" })
    public String mostrarHome(Model model) {
        model.addAttribute("trips", tripService.buscarTodos());
        return "Home";
    }

    @GetMapping("/Detalle/{id}")
    public String mostrarDetalle(@PathVariable Integer id, Model model) {
        Trip trip = tripService.buscarPorId(id);
        if (trip == null) {
            return "redirect:/home";
        }
        model.addAttribute("trip", trip);
        return "Detalle";
    }
}

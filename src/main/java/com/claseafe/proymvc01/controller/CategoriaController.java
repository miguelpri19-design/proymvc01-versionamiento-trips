package com.claseafe.proymvc01.controller;

import com.claseafe.proymvc01.model.Categoria;
import com.claseafe.proymvc01.service.ICategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    private final ICategoriaService categoriaService;

    public CategoriaController(ICategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", categoriaService.buscarTodas());
        return "categorias/lista";
    }

    @GetMapping("/crear")
    public String crear(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categorias/formCategoria";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
        Categoria categoria = categoriaService.buscarPorId(id);
        if (categoria == null) {
            attributes.addFlashAttribute("mensaje", "La categoria no existe.");
            return "redirect:/categorias";
        }
        model.addAttribute("categoria", categoria);
        return "categorias/formCategoria";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Categoria categoria, RedirectAttributes attributes) {
        categoriaService.guardar(categoria);
        attributes.addFlashAttribute("mensaje", "Categoria guardada correctamente.");
        return "redirect:/categorias";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes attributes) {
        categoriaService.eliminar(id);
        attributes.addFlashAttribute("mensaje", "Categoria eliminada correctamente.");
        return "redirect:/categorias";
    }
}

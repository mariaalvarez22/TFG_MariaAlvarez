package com.maria.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.maria.service.ProductoService;

@Controller
public class HomeController {

    private final ProductoService productoService;

    public HomeController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/")
    public String index(
            @RequestParam(name = "q", defaultValue = "") String q,
            @RequestParam(name = "categoria", defaultValue = "") String categoria,
            @RequestParam(name = "seccion", defaultValue = "") String seccion,
            @RequestParam(name = "sort", defaultValue = "categoria_asc") String sort, 
            Model model) {
            
        model.addAttribute("productos", productoService.listarFiltrado(q, categoria, seccion, sort));
        model.addAttribute("query", q);
        model.addAttribute("catSeleccionada", categoria);
        model.addAttribute("secSeleccionada", seccion);
        
        // CORRECCIÓN: En tu captura de pantalla el archivo es "Index.html"
        return "Index"; 
    }

    // NUEVO: Método para que la página de contacto funcione
    @GetMapping("/contacto")
    public String contacto() {
        // Esto buscará "contacto.html" en la carpeta templates
        return "contacto"; 
    }
}
package com.maria.controller;

import com.maria.entity.Producto;
import com.maria.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/producto")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Producto producto = productoService.obtener(id);
        if (producto == null) {
            return "redirect:/";
        }
        model.addAttribute("producto", producto);
        return "Detalle"; // Asegúrate de que tu HTML se llame Detalle.html
    }
}
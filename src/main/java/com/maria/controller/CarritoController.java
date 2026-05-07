package com.maria.controller;

import com.maria.model.Carrito;
import com.maria.model.ItemCarrito;
import com.maria.entity.Producto; // Asegúrate de importar tu entidad
import com.maria.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    private final Carrito carrito;
    private final ProductoService productoService;

    public CarritoController(Carrito carrito, ProductoService productoService) {
        this.carrito = carrito;
        this.productoService = productoService;
    }

    @GetMapping
    public String verCarrito(Model model) {
        model.addAttribute("items", carrito.getItems());
        model.addAttribute("total", carrito.getTotal());
        return "carrito"; 
    }

    // --- ¡ESTE MÉTODO ES EL QUE TE FALTA PARA EL BOTÓN DEL INDEX! ---
    @PostMapping("/agregar")
    public String agregar(@RequestParam Long id, @RequestParam int cantidad, RedirectAttributes flash) {
        Producto producto = productoService.obtener(id);
        if (producto != null) {
            carrito.agregarProducto(new ItemCarrito(producto, cantidad));
            flash.addFlashAttribute("success", "Producto añadido a la bolsa");
        }
        return "redirect:/"; // Vuelve a la tienda después de añadir
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam Long id, @RequestParam int cantidad, RedirectAttributes flash) {
        carrito.actualizarCantidad(id, cantidad);
        flash.addFlashAttribute("success", "Bolsa actualizada");
        return "redirect:/carrito";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        carrito.eliminar(id);
        flash.addFlashAttribute("success", "Producto quitado de la bolsa");
        return "redirect:/carrito";
    }

    @GetMapping("/vaciar")
    public String vaciar(RedirectAttributes flash) {
        carrito.vaciar();
        flash.addFlashAttribute("success", "Bolsa vaciada correctamente");
        return "redirect:/carrito";
    }

    @PostMapping("/confirmar")
    public String confirmarCompra(RedirectAttributes flash) {
        try {
            for (ItemCarrito item : carrito.getItems()) {
                productoService.descontarStock(item.getProducto().getId(), item.getCantidad());
            }
            carrito.vaciar(); 
            return "redirect:/carrito/pedido-realizado";
        } catch (RuntimeException e) {
            flash.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/carrito";
        }
    }

    @GetMapping("/pedido-realizado")
    public String pedidoRealizado() {
        return "pedido_confirmado"; 
    }
}
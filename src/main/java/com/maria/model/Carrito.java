package com.maria.model;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;
import java.io.Serializable; // AÑADIDO
import java.util.ArrayList;
import java.util.List;

@Component
@SessionScope
public class Carrito implements Serializable { // AÑADIDO Serializable

    private static final long serialVersionUID = 1L; // Recomendado para Serializable
    private List<ItemCarrito> items = new ArrayList<>();

    public List<ItemCarrito> getItems() {
        return items;
    }

    public void agregarProducto(ItemCarrito nuevoItem) {
        for (ItemCarrito item : items) {
            if (item.getProducto().getId().equals(nuevoItem.getProducto().getId())) {
                item.setCantidad(item.getCantidad() + nuevoItem.getCantidad());
                return;
            }
        }
        items.add(nuevoItem);
    }

    public void actualizarCantidad(Long id, int cantidad) {
        if (cantidad <= 0) {
            eliminar(id);
            return;
        }
        for (ItemCarrito item : items) {
            if (item.getProducto().getId().equals(id)) {
                item.setCantidad(cantidad);
                break;
            }
        }
    }

    public void eliminar(Long id) {
        items.removeIf(item -> item.getProducto().getId().equals(id));
    }

    public void vaciar() {
        items.clear();
    }

    public double getTotal() {
        return items.stream()
                    .mapToDouble(i -> i.getProducto().getPrecio() * i.getCantidad())
                    .sum();
    }

    // Útil para poner el número de artículos en la Navbar: ${@carrito.cantidadTotal}
    public int getCantidadTotal() {
        return items.stream().mapToInt(ItemCarrito::getCantidad).sum();
    }
}
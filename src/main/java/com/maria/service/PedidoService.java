package com.maria.service;

import com.maria.entity.*;
import com.maria.model.*;
import com.maria.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoService {
    @Autowired private PedidoRepository pedidoRepository;
    @Autowired private ProductoService productoService;

    @Transactional
    public void confirmarPedido(Carrito carrito) {

        if (carrito.getItems().isEmpty()) {
            throw new RuntimeException("El carrito está vacío");
        }

        Pedido pedido = new Pedido();
        pedido.setTotal(carrito.getTotal());
        // pedido.setFecha(new Date()); // Si tienes campo fecha, es buen momento para ponerla

        for (ItemCarrito item : carrito.getItems()) {
            Producto p = item.getProducto();
            
            // 1. Validar y descontar stock
            if (p.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + p.getNombre());
            }
            
            p.setStock(p.getStock() - item.getCantidad());
            // Usamos el service para guardar el producto actualizado
            productoService.guardar(p); 

            // 2. Crear la línea de detalle del pedido
            LineaPedido linea = new LineaPedido();
            linea.setProducto(p);
            linea.setCantidad(item.getCantidad());
            linea.setPrecioUnitario(p.getPrecio());
            
            // Relación bidireccional
            pedido.addLinea(linea);
        }
        
        // 3. Guardar el pedido completo (gracias a CascadeType.ALL guardará también las líneas)
        pedidoRepository.save(pedido);
    }
}
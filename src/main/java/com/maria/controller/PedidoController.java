package com.maria.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PedidoController {

    @GetMapping("/confirmar")

    public String confirmar(){

        return "pedidoConfirmado";

    }

}
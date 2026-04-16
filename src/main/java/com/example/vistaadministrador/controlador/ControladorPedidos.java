package com.example.vistaadministrador.controlador;

import com.example.vistaadministrador.DAO.DetallesPedido;
import com.example.vistaadministrador.DAO.Pedidos;
import com.example.vistaadministrador.services.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

@Controller
public class ControladorPedidos {

    @Autowired
    public Services services;

    @GetMapping("/pedidos/verDetalles")
    public String verDetallesPedido(@RequestParam(required = false) int id, Model model){

        ArrayList<DetallesPedido> detallesPedido = services.devolverDetallesDeUnPedido(id);
        model.addAttribute("detallesPedido", detallesPedido);

        return "DetallesPedido";
    }

    @GetMapping("/pedidos/productoModificarPC")
    public String pedidoModificarPC(@RequestParam(required = false) int id){

        Pedidos pedidos = services.devolverUnicoPedido(id);

        pedidos.setEstado("PC");
        services.subirPedidoModificado(pedidos);



        return "redirect:/pedidos";
    }

    @GetMapping("/pedidos/productoModificarPE")
    public String pedidoModificarPE(@RequestParam(required = false) int id){

        Pedidos pedidos = services.devolverUnicoPedido(id);

        pedidos.setEstado("PE");
        services.subirPedidoModificado(pedidos);



        return "redirect:/pedidos";
    }
    @GetMapping("/pedidos/productoModificarC")
    public String pedidoModificarC(@RequestParam(required = false) int id){

        Pedidos pedidos = services.devolverUnicoPedido(id);

        pedidos.setEstado("C");
        services.subirPedidoModificado(pedidos);



        return "redirect:/pedidos";
    }

    @GetMapping("/pedidos/productoModificarE")
    public String pedidoModificarE(@RequestParam(required = false) int id){

        Pedidos pedidos = services.devolverUnicoPedido(id);

        pedidos.setEstado("E");
        services.subirPedidoModificado(pedidos);



        return "redirect:/pedidos";
    }


}

package com.example.vistaadministrador.controlador;

import com.example.vistaadministrador.DAO.Categorias;
import com.example.vistaadministrador.DAO.Usuarios;
import com.example.vistaadministrador.services.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorCliente {

    @Autowired
    public Services services;

    @GetMapping("/clientes/clienteModificar")
    public String controladorModificarClientes(@RequestParam(required = false) int id, Model model){

        Usuarios usuarios = services.devolverUnicoUsuario(id);

        model.addAttribute("cliente", usuarios);

        return "modificarClientes";
    }

    @GetMapping("/clientes/clienteAdd")
    public String AddCliente(Model model){
        Usuarios usuarios = new Usuarios();
        usuarios.setId(0);
        usuarios.setIdRol(3);
        usuarios.setBaja((byte) 1);
        long millis=System.currentTimeMillis();
        java.sql.Date date=new java.sql.Date(millis);
        usuarios.setFechaAlta(date);
        model.addAttribute("cliente", usuarios);

        return "AddCliente";
    }

    @PostMapping("/clientes/clienteModificado")
    public String controladorClienteModificado(@ModelAttribute Usuarios cliente){

        services.subirUsuarioModificado(cliente);

        return "redirect:/clientes";
    }
    @GetMapping("/clientes/clientesBajar")
    public String controladorBajarClientes(@RequestParam(required = false) int id){

        Usuarios usuarios = services.devolverUnicoUsuario(id);

        usuarios.setBaja((byte) 0);

        services.subirUsuarioModificado(usuarios);

        return "redirect:/clientes";
    }

    @GetMapping("/clientes/clientesAlta")
    public String controladorDarAltaCliente(@RequestParam(required = false) int id){

        Usuarios usuarios = services.devolverUnicoUsuario(id);

        usuarios.setBaja((byte) 1);

        services.subirUsuarioModificado(usuarios);

        return "redirect:/clientes";
    }


}

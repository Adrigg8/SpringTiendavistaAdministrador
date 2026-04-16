package com.example.vistaadministrador.controlador;

import com.example.vistaadministrador.DAO.Categorias;
import com.example.vistaadministrador.DAO.Pedidos;
import com.example.vistaadministrador.DAO.Productos;
import com.example.vistaadministrador.DAO.Usuarios;
import com.example.vistaadministrador.services.Services;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.lang.reflect.Array;
import java.util.ArrayList;

@Controller
@RequestMapping("/")
@Log4j2
public class controlador {

    @Autowired
    public Services services;

    @GetMapping("")
    public String controladorLogin(HttpSession session) {

        session.setAttribute("usuarioSesion", null);
        return "login";
    }
    @GetMapping("logout")
    public String logOut(HttpSession session){
        session.setAttribute("usuarioSesion", null);

        return "login";
    }

    @GetMapping("/index")
    public String controladorIndice() {
        return "index";
    }


    @PostMapping("/login/submit")
    public String controlarLogin(@RequestParam String emailUsuario, String passwordUsuario, HttpSession session) {

        Usuarios logeado = services.comprobarLoginAdmin(emailUsuario, passwordUsuario);
        if (logeado == null) {
            return "login";
        } else {

            session.setAttribute("usuarioSesion", logeado);
            return "index";
        }
    }
    @PostMapping("/login/submitTrabajador")
    public String controlarLoginTrabajador(@RequestParam String emailUsuario, String passwordUsuario, HttpSession session) {

        Usuarios logeado = services.comprobarLoginTrabajador(emailUsuario, passwordUsuario);
        if (logeado == null) {
            return "login";
        } else {
            session.setAttribute("usuarioSesion", logeado);
            return "index";
        }
    }

    @GetMapping("/productos")
    public String controladorProductos(Model model) {

        ArrayList<Productos> todosProductos = services.DevolverTodosProductos();

        model.addAttribute("productos", todosProductos);

        return "productos";
    }

    @GetMapping("/categorias")
    public String controladorCategorias(Model model) {

        ArrayList<Categorias> categorias = services.devolverTodasCategorias();

        model.addAttribute("categorias", categorias);

        return "categorias";
    }

    @GetMapping("/clientes")
    public String controladorClientes(Model model){
        ArrayList<Usuarios> clientes = services.devolverClientes();
        model.addAttribute("clientes", clientes);

        return "clientes";
    }
    @GetMapping("/empleados")
    public String controladorEmpleados(Model model){
        ArrayList<Usuarios> empleados = services.devolverEmpleados();
        model.addAttribute("empleados", empleados);

        return "empleados";

    }
    @GetMapping("/pedidos")
    public String controladorPedidos(Model model){
        ArrayList<Pedidos> pedidos = services.devovlerTodoslosPedidos();
        model.addAttribute("pedidos", pedidos);

        return "pedidos";

    }

}

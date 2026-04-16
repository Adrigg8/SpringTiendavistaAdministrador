package com.example.vistaadministrador.controlador;


import com.example.vistaadministrador.DAO.Categorias;
import com.example.vistaadministrador.DAO.Productos;
import com.example.vistaadministrador.DAO.Usuarios;
import com.example.vistaadministrador.services.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.Date;
import java.util.ArrayList;

@Controller
public class ControladorProductos {

    @Autowired
    public Services services;

    @GetMapping("/productos/productoModificar")
    public String controladorModificarProductos(@RequestParam(required = false) int id, Model model){

        Productos productos = services.DevolverUnicoProducto(id);
        ArrayList<Categorias> categorias = services.devolverTodasCategorias();

        model.addAttribute("categorias", categorias);
        model.addAttribute("productos", productos);
        System.out.println(productos);
        return "modificarProductos";
    }
    @PostMapping("/productos/productoModificado")
    public String SubirProductoModificado(@ModelAttribute Productos productos){

        System.out.println("Entra en el controlador de recogida de la modificacion");
        ArrayList<Categorias> categorias = services.devolverTodasCategorias();
        productos.setCategoria(categorias.get(productos.getIdCategoria() - 1));
        System.out.println("Id del producto: " + productos.getId());
        services.subirProductoModificado(productos);

        return "redirect:/productos";
    }

    @GetMapping("/productos/productoAdd")
    public String AddProducto(Model model){

        ArrayList<Categorias> categorias = services.devolverTodasCategorias();
        model.addAttribute("categorias", categorias);
        Productos productos = new Productos();
        productos.setId(0);
        long millis=System.currentTimeMillis();
        java.sql.Date date=new java.sql.Date(millis);
        productos.setFechaAlta(date);
        productos.setBaja((byte) 1);
        model.addAttribute("productos", productos);

        return "AddProductos";
    }
    @GetMapping("/productos/productoBajar")
    public String controladorBajarProducto(@RequestParam(required = false) int id){

        Productos productos = services.DevolverUnicoProducto(id);

        productos.setBaja((byte) 0);

       services.subirProductoModificado(productos);

        return "redirect:/productos";
    }

    @GetMapping("/productos/productoAlta")
    public String controladorDarAltaProducto(@RequestParam(required = false) int id){

        Productos productos = services.DevolverUnicoProducto(id);

        productos.setBaja((byte) 1);

        services.subirProductoModificado(productos);

        return "redirect:/productos";
    }
}

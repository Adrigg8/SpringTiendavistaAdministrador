package com.example.vistaadministrador.controlador;


import com.example.vistaadministrador.DAO.Categorias;
import com.example.vistaadministrador.DAO.Productos;
import com.example.vistaadministrador.services.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorCategorias {

    @Autowired
    public Services services;

    @GetMapping("/categorias/categoriaModificar")
    public String ModificarCategorias(@RequestParam(required = false) int id, Model model){

            System.out.println(id);
            Categorias categorias = services.devolverCategoria(id);
            model.addAttribute("categorias", categorias);

            return "modificarCategoria";



    }
    @GetMapping("/categorias/categoriaAdd")
    public String AddCategorias(Model model){

        Categorias categorias = new Categorias();
        categorias.setId(0);

        model.addAttribute("categorias", categorias);
        return"AddCategoria";
    }


    @PostMapping("/categorias/categoriaModificada")
    public String subirCategoriaModificada(@ModelAttribute Categorias categorias){

        services.subirCategoriaModificada(categorias);

        return "redirect:/categorias";
    }
}

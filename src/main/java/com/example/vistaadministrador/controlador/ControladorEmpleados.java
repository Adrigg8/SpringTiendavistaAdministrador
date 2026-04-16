package com.example.vistaadministrador.controlador;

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
public class ControladorEmpleados {

    @Autowired
    public Services services;

    @GetMapping("/empleados/empleadoModificar")
    public String controladorModificarEmpleado(@RequestParam(required = false) int id, Model model){

        Usuarios usuarios = services.devolverUnicoUsuario(id);
        model.addAttribute("empleado", usuarios);

        return "modificarEmpleados";
    }

    @PostMapping("/empleados/empleadoModificado")
    public String controladorClienteModificado(@ModelAttribute Usuarios empleado){

        services.subirUsuarioModificado(empleado);

        return "redirect:/empleados";
    }

    @GetMapping("/empleados/empleadoAdd")
    public String AddEmpleado(Model model){
        Usuarios usuarios = new Usuarios();
        usuarios.setId(0);
        usuarios.setIdRol(2);
        usuarios.setBaja((byte) 1);
        long millis=System.currentTimeMillis();
        java.sql.Date date=new java.sql.Date(millis);
        usuarios.setFechaAlta(date);
        model.addAttribute("empleado",usuarios);

        return "AddEmpleado";
    }

    @GetMapping("/empleados/empleadoBajar")
    public String controladorBajarClientes(@RequestParam(required = false) int id){

        Usuarios usuarios = services.devolverUnicoUsuario(id);

        usuarios.setBaja((byte) 0);

        services.subirUsuarioModificado(usuarios);

        return "redirect:/empleados";
    }

    @GetMapping("/empleados/empleadoAlta")
    public String controladorDarAltaCliente(@RequestParam(required = false) int id){

        Usuarios usuarios = services.devolverUnicoUsuario(id);

        usuarios.setBaja((byte) 1);

        services.subirUsuarioModificado(usuarios);

        return "redirect:/empleados";
    }

}

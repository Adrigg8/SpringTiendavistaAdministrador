package com.example.vistaadministrador.services;

import com.example.vistaadministrador.DAO.*;
import com.example.vistaadministrador.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class Services {

    @Autowired
    public UserRepository crudRepository;


    public Usuarios comprobarLoginAdmin(String email, String pass) {
        ArrayList<Usuarios> admin = crudRepository.findByIdRol(1);

        for (int i = 0; i < admin.size(); i++) {
            if (email.equals(admin.get(i).getEmail()) && pass.equals(admin.get(i).getClave())) {
                return admin.get(i);
            }
            return null;
        }
        return null;

    }
    public Usuarios comprobarLoginTrabajador(String email, String pass) {
        ArrayList<Usuarios> admin = crudRepository.findByIdRol(2);

        for (int i = 0; i < admin.size(); i++) {
            if (email.equals(admin.get(i).getEmail()) && pass.equals(admin.get(i).getClave())) {
                return admin.get(i);
            }
            return null;
        }

        return null;

    }

    public Usuarios devolverUnicoUsuario(int id) {
        Usuarios usuarios = crudRepository.findById(id);

        return usuarios;
    }

    public void subirUsuarioModificado(Usuarios usuarios) {

        crudRepository.save(usuarios);

    }

    @Autowired
    public ProductRepository productRepository;

    public ArrayList<Productos> DevolverTodosProductos() {

        ArrayList<Productos> listaProductos = (ArrayList<Productos>) productRepository.findAll();

        return listaProductos;
    }


    public void UpdatearProducto(Productos producto) {

        productRepository.save(producto);
    }


    public Productos DevolverUnicoProducto(int id) {

        Productos productos = productRepository.findById(id);

        return productos;
    }

    public void subirProductoModificado(Productos productos) {

        productRepository.save(productos);

    }

    @Autowired
    public CategoryRepository categoryRepository;

    public ArrayList<Categorias> devolverTodasCategorias() {

        ArrayList<Categorias> listaCategorias = (ArrayList<Categorias>) categoryRepository.findAll();

        return listaCategorias;
    }

    public Categorias devolverCategoria(int id) {

        Categorias categorias = categoryRepository.findById(id);

        return categorias;

    }

    public void subirCategoriaModificada(Categorias categorias) {

        categoryRepository.save(categorias);

    }

    public ArrayList<Usuarios> devolverClientes() {
        ArrayList<Usuarios> clientes = crudRepository.findByIdRol(3);

        return clientes;
    }
    public ArrayList<Usuarios> devolverEmpleados(){
        ArrayList<Usuarios> empleados = crudRepository.findByIdRol(2);

        return empleados;
    }

    @Autowired
    public OrderRepository orderRepository;

    public ArrayList<Pedidos> devovlerTodoslosPedidos(){
        ArrayList<Pedidos> pedidos = new ArrayList<Pedidos>();
         pedidos = (ArrayList<Pedidos>) orderRepository.findAll();

         return pedidos;
    }
    public Pedidos devolverUnicoPedido(int id){
        Pedidos pedidos = orderRepository.findById(id);
        return  pedidos;
    }
    public void subirPedidoModificado(Pedidos pedidos){

        orderRepository.save(pedidos);

    }




    @Autowired
    public DetailsRepository detailsRepository;



    public ArrayList<DetallesPedido> devolverDetallesPedido(){

        ArrayList<DetallesPedido> detallesPedidos = (ArrayList<DetallesPedido>) detailsRepository.findAll();

        return detallesPedidos;

    }


    public ArrayList<DetallesPedido> devolverDetallesDeUnPedido(int id){
        ArrayList<DetallesPedido> detallesPedidos = (ArrayList<DetallesPedido>) detailsRepository.findAllByIdPedido(id);
        return detallesPedidos;
    }

}


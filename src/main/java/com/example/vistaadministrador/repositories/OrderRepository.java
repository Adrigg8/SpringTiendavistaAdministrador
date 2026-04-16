package com.example.vistaadministrador.repositories;

import com.example.vistaadministrador.DAO.Categorias;
import com.example.vistaadministrador.DAO.Pedidos;
import com.example.vistaadministrador.DAO.Productos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Pedidos, Integer> {

    public Pedidos findById(int id);

}

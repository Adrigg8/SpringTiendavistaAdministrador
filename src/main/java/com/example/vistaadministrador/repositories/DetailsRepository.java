package com.example.vistaadministrador.repositories;

import com.example.vistaadministrador.DAO.DetallesPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
@Repository
public interface DetailsRepository extends JpaRepository<DetallesPedido, Integer> {

    public DetallesPedido findById(int id);
    public ArrayList<DetallesPedido> findAllByIdPedido(int id);

}

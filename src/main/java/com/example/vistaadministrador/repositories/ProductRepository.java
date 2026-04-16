package com.example.vistaadministrador.repositories;

import com.example.vistaadministrador.DAO.Productos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Productos, Integer> {

public Productos findById(int id);

}

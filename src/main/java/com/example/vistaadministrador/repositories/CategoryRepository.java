package com.example.vistaadministrador.repositories;


import com.example.vistaadministrador.DAO.Categorias;
import com.example.vistaadministrador.DAO.Productos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Categorias, Integer> {
    public Categorias findById(int id);

}

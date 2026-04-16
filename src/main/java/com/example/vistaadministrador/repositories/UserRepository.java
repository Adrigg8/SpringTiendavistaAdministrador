package com.example.vistaadministrador.repositories;

import com.example.vistaadministrador.DAO.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface UserRepository extends JpaRepository<Usuarios, Integer> {

    public ArrayList<Usuarios> findByIdRol(Integer numero);
    public Usuarios findById(int numero);


}

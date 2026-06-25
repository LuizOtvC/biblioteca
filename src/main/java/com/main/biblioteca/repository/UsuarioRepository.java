/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.biblioteca.repository;

import com.main.biblioteca.model.UsuarioDto;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Aluno
 */
@Repository
public interface UsuarioRepository extends JpaRepository <UsuarioDto, Long>{
    
    @Query("select u from UsuarioDto u where u.email = ?1 and u.senha = ?2")
        Optional<UsuarioDto> findByEmailAndPassword(String email, String senha);
        
        @Query("select u from UsuarioDto u where u.email = ?1")
        Optional<UsuarioDto> findByEmail(String email);
        
        @Query("select u from UsuarioDto u where u.role = ?1")
        Optional<UsuarioDto> findByRole(boolean role);
}

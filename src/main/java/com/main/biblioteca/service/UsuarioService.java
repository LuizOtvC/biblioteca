/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.biblioteca.service;

import com.main.biblioteca.model.UsuarioDto;
import com.main.biblioteca.repository.UsuarioRepository;
import java.util.Optional;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository user;
    
    public Optional<UsuarioDto> logar(String email, String senha){
        return user.findByEmailAndPassword(email, senha);
    }
    
    public Optional<UsuarioDto> role(boolean role){
        Optional<UsuarioDto> usera = user.findByRole(role);
        if(usera.equals(false)){
            System.out.println("não é");
        }else{
            System.out.println("é");
        }
        return usera;
    }
}

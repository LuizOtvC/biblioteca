/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.biblioteca.controller;


import com.main.biblioteca.model.UsuarioDto;
import com.main.biblioteca.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Aluno
 */
@Controller
public class UserController {
    
    @Autowired
    private UsuarioService service;
    
    @GetMapping("/logar")
        public String paginaLogin(Model model) {
            model.addAttribute("user", new UsuarioDto());
            return "logar";
    }
        
    @PostMapping("/logar")
    public String Logar(@RequestParam String email, @RequestParam String senha, HttpSession session, Model model, boolean role){
         Optional<UsuarioDto> user = service.logar(email, senha);
         Optional<UsuarioDto> usera = service.role(role);
         if (user.isPresent()) {
            session.setAttribute("user", user.get());
            return "redirect:/home";
        }
         
        session.setAttribute("user", new UsuarioDto());
        model.addAttribute("erro", "Email ou senha inválidos");
        return "logar";
    }
    }

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.biblioteca.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.sql.Date;

/**
 *
 * @author Aluno
 */
@Entity
@Table(name = "emprestimo")
public class EmprestimoDto {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "data_retirada")
    private Date dataRetirada;
    @Column(name = "data_devolucao")
    private Date dataDevolucao;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livro", referencedColumnName = "id", nullable = false)
    private LivroDto livroId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario", referencedColumnName = "id", nullable = false)
    private UsuarioDto usuarioId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(Date dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }


    public LivroDto getLivroId() {
        return livroId;
    }

    public void setLivroId(LivroDto livroId) {
        this.livroId = livroId;
    }

    public UsuarioDto getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(UsuarioDto usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    
    
}

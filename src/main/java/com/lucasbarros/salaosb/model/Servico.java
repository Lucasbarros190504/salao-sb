package com.lucasbarros.salaosb.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;

import java.math.BigDecimal;

@Entity
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Digits(integer = 8,
            fraction = 2,
            message = "O preço deve ter no maximo 8 digítos inteiros e 2 casas decimais")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    @Column(nullable = false)
    private Integer duracaoMinutos;


    public Servico() {}

    public Servico(String nome, BigDecimal preco, Integer duracaoMinutos) {
        this.nome = nome;
        this.preco = preco;
        this.duracaoMinutos = duracaoMinutos;
    }

    public Long getId(){
        return this.id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public BigDecimal getPreco(){
        return preco;
    }

    public void setPreco(BigDecimal preco){
        this.preco = preco;
    }

    public Integer getDuracaoMinutos(){
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(Integer duracaoMinutos){
        this.duracaoMinutos = duracaoMinutos;
    }


}

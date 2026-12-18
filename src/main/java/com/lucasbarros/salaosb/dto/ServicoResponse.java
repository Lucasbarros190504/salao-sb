package com.lucasbarros.salaosb.dto;

import java.math.BigDecimal;

public class ServicoResponse {
    private String nome;
    private Long id;
    private BigDecimal preco;
    private Integer duracaoMinutos;


    public ServicoResponse(Long id, String nome, BigDecimal preco, Integer duracaoMinutos){
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.duracaoMinutos = duracaoMinutos;
    }

    public Long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public BigDecimal getPreco(){
        return preco;
    }

    public Integer getDuracaoMinutos(){
        return duracaoMinutos;
    }

}

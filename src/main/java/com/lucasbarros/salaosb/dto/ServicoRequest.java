package com.lucasbarros.salaosb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ServicoRequest {

    @NotBlank(
            message = "O nome do serviço é obrigatório")
    @Size(max = 100,
            message = "O nome deve conter no máximo 100 caracteres")
    private String nome;

    @NotNull(
            message = "O preço tem que ter algum valor")
    @Positive(
            message = "O valor tem que ser maior que 0")
    private BigDecimal preco;

    @NotNull(
            message = "A duração de tempo tem que ser informada"
    )
    @Positive(
            message = "A duração tem que ser maior que 0"
    )
    private Integer duracaoMinutos;


    public String getNome(){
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

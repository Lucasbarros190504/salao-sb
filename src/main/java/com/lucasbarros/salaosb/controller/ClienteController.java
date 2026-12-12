package com.lucasbarros.salaosb.controller;


import com.lucasbarros.salaosb.dto.ClienteRequest;
import com.lucasbarros.salaosb.model.Cliente;
import com.lucasbarros.salaosb.service.ClienteService;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

@RestController
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService){
        this.clienteService = clienteService;
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cliente cadastrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos: campo obrigatório vazio ou valor em formato incorreto",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    type = "object",
                                    example = "{\"email\":[\"O e-mail deve ter um formato válido\"]}"
                            )
    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Já existe um cliente com esse e-mail ou CPF",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    type = "object",
                                    example = "{\"erro\":\"mensagem de duplicidade\"}"
                            )
                    )
            )
    })
    @PostMapping("/clientes")
    public Cliente cadastrarCliente(@Valid @RequestBody ClienteRequest clienteRequest ){
        return clienteService.cadastrarCliente(clienteRequest);
    }

    @ApiResponse(
            responseCode = "200",
            description = "Lista de clientes retornada com sucesso"
    )
    @GetMapping("/clientes")
    public List<Cliente> listarClientes(){
        return clienteService.listarClientes();
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cliente encontrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Cliente não encontrado",
                    content = @Content
            )
    })
    @GetMapping("/clientes/{id}")
    public ResponseEntity<Cliente> buscarPeloId(@PathVariable Long id){
        Optional<Cliente> clienteEncontrado = clienteService.buscarPeloId(id);

        if(clienteEncontrado.isPresent()){
            return ResponseEntity.ok(clienteEncontrado.get());
        }

        return ResponseEntity.notFound().build();
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Cliente removido com sucesso",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Cliente não encontrado para remoção",
                    content = @Content
            )
    })
    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<Void> removerCliente(@PathVariable Long id){
        boolean removido = clienteService.removerCliente(id);

        if(!removido){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cliente atualizado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Cliente não encontrado para atualização",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos: campo obrigatório vazio ou valor em formato incorreto",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    type = "object",
                                    example = "{\"email\":[\"O e-mail deve ter um formato válido\"]}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Já existe um cliente com esse e-mail ou CPF",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    type = "object",
                                    example = "{\"erro\":\"mensagem de duplicidade\"}"
                            )
                    )

            )
    })
    @PutMapping("/clientes/{id}")
    public ResponseEntity<Cliente> atualizarCliente(@PathVariable Long id, @Valid @RequestBody ClienteRequest cliente){
        Optional<Cliente> clienteAtualizado = clienteService.atualizarCliente(id, cliente);

        if(clienteAtualizado.isPresent()){
            return ResponseEntity.ok(clienteAtualizado.get());
        }

        return ResponseEntity.notFound().build();
    }




}

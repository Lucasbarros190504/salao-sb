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
import com.lucasbarros.salaosb.dto.ClienteResponse;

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
    public ClienteResponse cadastrarCliente(@Valid @RequestBody ClienteRequest clienteRequest ){
        Cliente cliente = clienteService.cadastrarCliente(clienteRequest);
        return new ClienteResponse(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getTelefone()
        );


    }

    @ApiResponse(
            responseCode = "200",
            description = "Lista de clientes retornada com sucesso"
    )
    @GetMapping("/clientes")
    public List<ClienteResponse> listarClientes(){
        return clienteService.listarClientes().stream()
                .map(cliente -> new ClienteResponse(
                        cliente.getId(),
                        cliente.getNome(),
                        cliente.getEmail(),
                        cliente.getTelefone()
                ))
                .toList();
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
    public ResponseEntity<ClienteResponse> buscarPeloId(@PathVariable Long id){
        Optional<Cliente> clienteEncontrado = clienteService.buscarPeloId(id);

        if(clienteEncontrado.isPresent()){
            Cliente cliente = clienteEncontrado.get();

            ClienteResponse resposta = new ClienteResponse(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getEmail(),
                    cliente.getTelefone()
            );

            return ResponseEntity.ok(resposta);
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
    public ResponseEntity<ClienteResponse> atualizarCliente(@PathVariable Long id, @Valid @RequestBody ClienteRequest cliente){
        Optional<Cliente> clienteAtualizado = clienteService.atualizarCliente(id, cliente);

        if(clienteAtualizado.isPresent()){
            Cliente clienteSalvo = clienteAtualizado.get();
            ClienteResponse resposta = new ClienteResponse(
                    clienteSalvo.getId(),
                    clienteSalvo.getNome(),
                    clienteSalvo.getEmail(),
                    clienteSalvo.getTelefone() 
            );

            return ResponseEntity.ok(resposta);
        }

        return ResponseEntity.notFound().build();
    }




}

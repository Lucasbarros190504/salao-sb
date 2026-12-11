package com.lucasbarros.salaosb.controller;


import com.lucasbarros.salaosb.dto.ClienteRequest;
import com.lucasbarros.salaosb.model.Cliente;
import com.lucasbarros.salaosb.service.ClienteService;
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

    @PostMapping("/clientes")
    public Cliente cadastrarCliente(@Valid @RequestBody ClienteRequest clienteRequest ){
        return clienteService.cadastrarCliente(clienteRequest);
    }

    @GetMapping("/clientes")
    public List<Cliente> listarClientes(){
        return clienteService.listarClientes();
    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<Cliente> buscarPeloId(@PathVariable Long id){
        Optional<Cliente> clienteEncontrado = clienteService.buscarPeloId(id);

        if(clienteEncontrado.isPresent()){
            return ResponseEntity.ok(clienteEncontrado.get());
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<Void> removerCliente(@PathVariable Long id){
        boolean removido = clienteService.removerCliente(id);

        if(!removido){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/clientes/{id}")
    public ResponseEntity<Cliente> atualizarCliente(@PathVariable Long id, @Valid @RequestBody ClienteRequest cliente){
        Optional<Cliente> clienteAtualizado = clienteService.atualizarCliente(id, cliente);

        if(clienteAtualizado.isPresent()){
            return ResponseEntity.ok(clienteAtualizado.get());
        }

        return ResponseEntity.notFound().build();
    }




}

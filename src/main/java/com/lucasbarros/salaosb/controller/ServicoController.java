package com.lucasbarros.salaosb.controller;

import com.lucasbarros.salaosb.dto.ServicoRequest;
import com.lucasbarros.salaosb.dto.ServicoResponse;
import com.lucasbarros.salaosb.model.Servico;
import com.lucasbarros.salaosb.service.ServicoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ServicoController {
    private final ServicoService servicoService;

    public ServicoController(ServicoService servicoService){
        this.servicoService = servicoService;
    }



    @PostMapping("/servicos")
    public ServicoResponse cadastrarServico(@RequestBody @Valid ServicoRequest servicoRequest){
        Servico servicoSalvo = servicoService.cadastrarServico(servicoRequest);

        ServicoResponse servicoResponse = new ServicoResponse(
                servicoSalvo.getId(),
                servicoSalvo.getNome(),
                servicoSalvo.getPreco(),
                servicoSalvo.getDuracaoMinutos()
        );

        return servicoResponse;

    }

    @GetMapping("/servicos")
    public List<ServicoResponse> listarServicos(){
        return servicoService.listarServicos().stream()
                .map(servico -> new ServicoResponse(
                        servico.getId(),
                        servico.getNome(),
                        servico.getPreco(),
                        servico.getDuracaoMinutos()
                ))
                .toList();
    }

    @GetMapping("/servicos/{id}")
    public ResponseEntity<ServicoResponse> buscarServicoPorId(@PathVariable Long id){
        Optional<Servico> servicoEncontrado = servicoService.buscarServicoPorId(id);

        if(servicoEncontrado.isPresent()){
            ServicoResponse servicoResponse = new ServicoResponse(
                    servicoEncontrado.get().getId(),
                    servicoEncontrado.get().getNome(),
                    servicoEncontrado.get().getPreco(),
                    servicoEncontrado.get().getDuracaoMinutos()
            );
            return ResponseEntity.ok(servicoResponse);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/servicos/{id}")
    public ResponseEntity<ServicoResponse> atualizarServico(@PathVariable Long id, @RequestBody @Valid ServicoRequest servicoRequest){
        Optional<Servico> servicoAtualizado = servicoService.atualizarServico(id,servicoRequest);

        if(servicoAtualizado.isPresent()) {
            Servico servico = servicoAtualizado.get();

            ServicoResponse resposta = new ServicoResponse(
                    servico.getId(),
                    servico.getNome(),
                    servico.getPreco(),
                    servico.getDuracaoMinutos()
            );
            return ResponseEntity.ok(resposta);
        }
        return ResponseEntity.notFound().build();
    }


    @DeleteMapping("/servicos/{id}")
    public ResponseEntity<Void> removerServico(@PathVariable Long id){
        boolean removido = servicoService.removerServico(id);
        if(!removido){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok().build();
    }

}

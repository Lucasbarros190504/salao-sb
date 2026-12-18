package com.lucasbarros.salaosb.service;

import com.lucasbarros.salaosb.dto.ServicoRequest;
import com.lucasbarros.salaosb.model.Servico;
import com.lucasbarros.salaosb.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoService{

    private final ServicoRepository servicoRepository;


    public ServicoService(ServicoRepository servicoRepository){
        this.servicoRepository = servicoRepository;
    }

    public Servico cadastrarServico(ServicoRequest servicoRequest){
        Servico servico = new Servico(
                servicoRequest.getNome(),
                servicoRequest.getPreco(),
                servicoRequest.getDuracaoMinutos()
        );
        return servicoRepository.save(servico);
    }

    public List<Servico> listarServicos(){
        return servicoRepository.findAll();
    }

    public Optional<Servico> buscarServicoPorId(Long idServico){
        if (idServico == null) {
            return Optional.empty();
        }
        return servicoRepository.findById(idServico);
    }


    public Optional<Servico> atualizarServico(Long id,ServicoRequest servicoRequest){
        Optional<Servico> servico = buscarServicoPorId(id);

        if (servico.isPresent()){
            servico.get().setNome(servicoRequest.getNome());
            servico.get().setPreco(servicoRequest.getPreco());
            servico.get().setDuracaoMinutos(servicoRequest.getDuracaoMinutos());

             return Optional.of(servicoRepository.save(servico.get()));
        }


        return Optional.empty();
    }

    public boolean removerServico(Long idServico){
        Optional<Servico> servico = buscarServicoPorId(idServico);

        if(servico.isPresent()){
            servicoRepository.deleteById(idServico);
            return true;
        }

        return false;
    }









}

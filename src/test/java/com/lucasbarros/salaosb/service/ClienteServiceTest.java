package com.lucasbarros.salaosb.service;

import com.lucasbarros.salaosb.dto.ClienteRequest;
import com.lucasbarros.salaosb.model.Cliente;
import com.lucasbarros.salaosb.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.lucasbarros.salaosb.exception.ClienteDuplicadoException;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;


    @Test
    void clienteDuplicadoExceptionTest() {

        ClienteRequest clienteRequest = new ClienteRequest();
                clienteRequest.setNome("Lucas barros");
                clienteRequest.setEmail("lucasbarros1@gmail.com");
                clienteRequest.setTelefone("4521987564");
                clienteRequest.setCpf("78320154965");


        when(clienteRepository.existsByEmail(clienteRequest.getEmail()))
                .thenReturn(true);

        assertThrows(
                ClienteDuplicadoException.class ,
                () -> clienteService.cadastrarCliente(clienteRequest)
        );
    }

    @Test
    void clienteCpfDuplicadoExceptionTest() {
        ClienteRequest clienteRequest = new ClienteRequest();
                clienteRequest.setNome("Jose");
                clienteRequest.setEmail("jose1@gmail.com");
                clienteRequest.setTelefone("1245846971");
                clienteRequest.setCpf("94524633541");

        when(clienteRepository.existsByEmail(clienteRequest.getEmail()))
                .thenReturn(false);
        when(clienteRepository.existsByCpf(clienteRequest.getCpf()))
                .thenReturn(true);

        assertThrows(
                ClienteDuplicadoException.class ,
                () -> clienteService.cadastrarCliente(clienteRequest)
        );
    }

    @Test
    void cadastroSemDuplicidadeRetornaCliente() {
        ClienteRequest clienteRequest = new ClienteRequest();
                clienteRequest.setNome("jonas");
                clienteRequest.setEmail("jonas1@gmail.com");
                clienteRequest.setTelefone("8157434215");
                clienteRequest.setCpf("45981633471");

        Cliente clienteEsperado = new Cliente(
                "jonas",
                "jonas1@gmail.com",
                "8157434215",
                "45981633471"
        );

        when(clienteRepository.existsByEmail(clienteRequest.getEmail()))
                .thenReturn(false);
        when(clienteRepository.existsByCpf(clienteRequest.getCpf()))
                .thenReturn(false);
        when(clienteRepository.save(any(Cliente.class)))
                .thenReturn(clienteEsperado);

        Cliente clienteSalvo = clienteService.cadastrarCliente(clienteRequest);
        assertSame(clienteEsperado, clienteSalvo);
    }

    @Test
    void atualizarClienteComIdInexistenteRetornaVazio(){
        when(clienteRepository.findById(999L))
                .thenReturn(Optional.empty());

        ClienteRequest clienteRequest = new ClienteRequest();

        Optional<Cliente> resultado = clienteService.atualizarCliente(999L, clienteRequest);

        assertTrue(resultado.isEmpty());
    }

    @Test
    void atualizarClienteComEmailExistente(){
        Cliente clienteExistente = new Cliente(
                "jonas",
                "jonas12@gmail.com",
                "8196523345",
                "45233614752"
        );
        ClienteRequest dadosAtualizados = new ClienteRequest();
                dadosAtualizados.setEmail("joao2@gmail.com");

        when(clienteRepository.findById(1L))
                .thenReturn(Optional.of(clienteExistente));
        when(clienteRepository.existsByEmailAndIdNot(dadosAtualizados.getEmail(), 1L))
                .thenReturn(true);

        assertThrows(
                ClienteDuplicadoException.class ,
                () -> clienteService.atualizarCliente(1L, dadosAtualizados)
        );
    }

    @Test
    void atualizarClienteComCpfDuplicadoLancaExcecao() {
        Cliente clienteExistente = new Cliente(
                "maria",
                "maria1@gmail.com",
                "1223985410",
                "65174410321"
        );

        ClienteRequest dadosAtualizados = new ClienteRequest();
                dadosAtualizados.setEmail("maria2@gmail.com");
                dadosAtualizados.setCpf("30125410987");


        when(clienteRepository.findById(1L))
                .thenReturn(Optional.of(clienteExistente));
        when(clienteRepository.existsByEmailAndIdNot(dadosAtualizados.getEmail(), 1L))
                .thenReturn(false);
        when(clienteRepository.existsByCpfAndIdNot(dadosAtualizados.getCpf(), 1L))
                .thenReturn(true);

        assertThrows(
                ClienteDuplicadoException.class ,
                () -> clienteService.atualizarCliente(1L, dadosAtualizados)
        );
    }

    @Test
    void atualizarClienteSemDuplicidadeRetornaClienteAtualizado() {
        Cliente clienteExistente = new Cliente(
                "vinicius",
                "vinicius3@gmail.com",
                "8196334752",
                "13765234125"
        );

        ClienteRequest viniciusAtualizado = new ClienteRequest();
                viniciusAtualizado.setNome("vinicius junior");
                viniciusAtualizado.setEmail("vinicius34@gmail.com");
                viniciusAtualizado.setTelefone("8195201364");
                viniciusAtualizado.setCpf("13740561487");


        when(clienteRepository.findById(1L))
                .thenReturn(Optional.of(clienteExistente));
        when(clienteRepository.existsByEmailAndIdNot(viniciusAtualizado.getEmail(), 1L))
                .thenReturn(false);
        when(clienteRepository.existsByCpfAndIdNot(viniciusAtualizado.getCpf(), 1L))
                .thenReturn(false);
        when(clienteRepository.save(any(Cliente.class)))
                .thenReturn(clienteExistente);

        Optional<Cliente> resultado = clienteService.atualizarCliente(1L, viniciusAtualizado);

        assertTrue(resultado.isPresent());
        assertEquals(viniciusAtualizado.getEmail(), resultado.get().getEmail());
        assertEquals(viniciusAtualizado.getCpf(), resultado.get().getCpf());
        assertEquals(viniciusAtualizado.getNome(), resultado.get().getNome());
        assertEquals(viniciusAtualizado.getTelefone(), resultado.get().getTelefone());

    }


    @Test
    void buscarClienteExistenteRetornaCliente() {
        Cliente clienteExistente = new Cliente(
                "marcos",
                "marcos4@gmail.com",
                "8195203406",
                "15462841032"
        );

        when(clienteRepository.findById(1L))
                .thenReturn(Optional.of(clienteExistente));

        Optional<Cliente> resultado = clienteService.buscarPeloId(1L);
        assertTrue(resultado.isPresent());
        assertSame(clienteExistente, resultado.get());

    }

    @Test
    void buscarClienteInexistenteRetornaOptionalVazio() {
        when(clienteRepository.findById(1L))
                .thenReturn(Optional.empty());
        Optional<Cliente> resultado = clienteService.buscarPeloId(1L);
        assertTrue(resultado.isEmpty());
    }

    @Test
    void removerClienteInexistenteRetornaFalse() {
        when(clienteRepository.existsById(1L))
                .thenReturn(false);

        assertFalse(clienteService.removerCliente(1L));
    }

    @Test
    void removerClienteExistenteRetornaTrue() {
        when(clienteRepository.existsById(1L))
                .thenReturn(true);

        assertTrue(clienteService.removerCliente(1L));
        verify(clienteRepository).deleteById(1L);
    }
}

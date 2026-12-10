package com.lucasbarros.salaosb.service;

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

        Cliente cliente = new Cliente(
                "Lucas barros",
                "lucasbarros1@gmail.com",
                "4521987564",
                "78320154965"
        );

        when(clienteRepository.existsByEmail(cliente.getEmail()))
                .thenReturn(true);

        assertThrows(
                ClienteDuplicadoException.class ,
                () -> clienteService.cadastrarCliente(cliente)
        );
    }

    @Test
    void clienteCpfDuplicadoExceptionTest() {
        Cliente cliente = new Cliente(
                "Jose",
                "jose1@gmail.com",
                "1245846971",
                "94524633541"
        );
        when(clienteRepository.existsByEmail(cliente.getEmail()))
                .thenReturn(false);
        when(clienteRepository.existsByCpf(cliente.getCpf()))
                .thenReturn(true);

        assertThrows(
                ClienteDuplicadoException.class ,
                () -> clienteService.cadastrarCliente(cliente)
        );
    }

    @Test
    void cadastroSemDuplicidadeRetornaCliente() {
        Cliente cliente = new Cliente(
                "jonas",
                "jonas1@gmail.com",
                "8157434215",
                "45981633471"
        );
        when(clienteRepository.existsByEmail(cliente.getEmail()))
                .thenReturn(false);
        when(clienteRepository.existsByCpf(cliente.getCpf()))
                .thenReturn(false);
        when(clienteRepository.save(any(Cliente.class)))
                .thenReturn(cliente);

        Cliente clienteSalvo = clienteService.cadastrarCliente(cliente);
        assertSame(cliente, clienteSalvo);
    }

    @Test
    void atualizarClienteComIdInexistenteRetornaVazio(){
        when(clienteRepository.findById(999L))
                .thenReturn(Optional.empty());

        Cliente cliente = new Cliente(
                "maicon",
                "maicon1@gmail.com",
                "4321569874",
                "16524432152"
        );
        Optional<Cliente> resultado = clienteService.atualizarCliente(999L, cliente);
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
        Cliente dadosAtualizados = new Cliente(
                "joao",
                "joao2@gmail.com",
                "1354264812",
                "54123321054"
        );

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

        Cliente dadosAtualizados = new Cliente(
                "maria",
                "maria2@gmail.com",
                "5264103658",
                "30125410987"
        );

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

        Cliente viniciusAtualizado = new Cliente(
                "vinicius junior",
                "vinicius34@gmail.com",
                "8195201364",
                "13740561487"
        );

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

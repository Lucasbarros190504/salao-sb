package com.lucasbarros.salaosb.service;

import com.lucasbarros.salaosb.model.Cliente;
import com.lucasbarros.salaosb.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import com.lucasbarros.salaosb.exception.ClienteDuplicadoException;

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


}

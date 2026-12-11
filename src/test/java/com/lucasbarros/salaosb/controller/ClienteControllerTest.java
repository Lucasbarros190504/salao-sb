package com.lucasbarros.salaosb.controller;

import com.lucasbarros.salaosb.dto.ClienteRequest;
import com.lucasbarros.salaosb.exception.ClienteDuplicadoException;
import com.lucasbarros.salaosb.model.Cliente;
import com.lucasbarros.salaosb.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(ClienteController.class)
public class ClienteControllerTest {

    @MockitoBean
    private ClienteService clienteService;

    @Autowired
    private MockMvc mockMvc;



    @Test
    void cadastroComEmailDuplicadoRetorna409() throws Exception {
        when(clienteService.cadastrarCliente(any(ClienteRequest.class)))
                .thenThrow(new ClienteDuplicadoException("Este e-mail já está em uso"));

        String json = """
               {
                  "nome": "Ana Teste",
                  "email": "ana.teste@example.com",
                  "telefone": "85999990000",
                  "cpf": "12345678900"
               }
               """;
        mockMvc.perform(post("/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.erro").value("Este e-mail já está em uso"));
    }

    @Test
    void cadastroComEmailInvalidoRetorna400() throws Exception{

        String json = """
               {
                "nome": "Ana Teste",
                  "email": "anaexample.com",
                  "telefone": "85999990000",
                  "cpf": "12345678900"
               }
               """;
        mockMvc.perform(post("/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.email[0]").value("O e-mail deve ter um formato válido"));
    }

    @Test
    void cadastroValidoRetorna200() throws Exception {
        Cliente cliente = new Cliente(
                "Lucas barros",
                "lucasbarros@gmail.com",
                "4475874215",
                "98765463609");
        String json = """
                {
                 "nome": "Lucas barros",
                 "email": "lucasbarros@gmail.com",
                 "telefone": "4475874215",
                 "cpf": "98765463609"
                }
                """;
        when(clienteService.cadastrarCliente(any(ClienteRequest.class)))
               .thenReturn(cliente);
        mockMvc.perform(post("/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Lucas barros"))
                .andExpect(jsonPath("$.email").value("lucasbarros@gmail.com"))
                .andExpect(jsonPath("$.telefone").value("4475874215"))
                .andExpect(jsonPath("$.cpf").value("98765463609"));


    }

    @Test
    void encontrarClienteRetorna200() throws Exception {
        Cliente cliente = new Cliente(
                "Paulo cesar",
                "paulocesar22@gmail.com",
                "1044682157",
                "16448203496"
        );
        when(clienteService.buscarPeloId(1L))
                .thenReturn(Optional.of(cliente));

        mockMvc.perform(get("/clientes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Paulo cesar"))
                .andExpect(jsonPath("$.email").value("paulocesar22@gmail.com"))
                .andExpect(jsonPath("$.telefone").value("1044682157"))
                .andExpect(jsonPath("$.cpf").value("16448203496"));

    }

    @Test
    void clienteNaoEncontradoRetorna404() throws Exception {
        when(clienteService.buscarPeloId(999L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/clientes/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void listarClientesRetorna200() throws Exception {
        Cliente cliente = new Cliente(
                "Gustavo luiz",
                "gustavoluiz1@gmail.com",
                "6584297113",
                "69553428748"
        );

        when(clienteService.listarClientes())
                .thenReturn(List.of(cliente));

        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Gustavo luiz"))
                .andExpect(jsonPath("$[0].email").value("gustavoluiz1@gmail.com"))
                .andExpect(jsonPath("$[0].telefone").value("6584297113"))
                .andExpect(jsonPath("$[0].cpf").value("69553428748"));
    }

    @Test
    void excluirClienteRetorna204() throws Exception {
        when(clienteService.removerCliente(1L))
                .thenReturn(true);

        mockMvc.perform(delete("/clientes/1"))
                .andExpect(status().isNoContent());

    }

    @Test
    void excluirClienteRetorna404() throws Exception {
        when(clienteService.removerCliente(444L))
                .thenReturn(false);

        mockMvc.perform(delete("/clientes/444"))
                .andExpect(status().isNotFound());
    }

    @Test
    void atualizarClienteRetorna200() throws Exception {
        Cliente cliente = new Cliente(
                "Pedro barros",
                "pedrobarros2@gmail.com",
                "1452463875",
                "66853422015"
        );

        when(clienteService.atualizarCliente(eq(1L), any(ClienteRequest.class)))
                .thenReturn(Optional.of(cliente));

        String json = """
                {
                    "nome": "Pedro barros",
                    "email": "pedrobarros2@gmail.com",
                    "telefone": "1452463875",
                    "cpf": "66853422015"
                }
                """;

        mockMvc.perform(put("/clientes/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Pedro barros"))
                .andExpect(jsonPath("$.email").value("pedrobarros2@gmail.com"))
                .andExpect(jsonPath("$.telefone").value("1452463875"))
                .andExpect(jsonPath("$.cpf").value("66853422015"));


    }

    @Test
    void atualizarClienteRetorna404() throws Exception {

        String json = """
                {
                    "nome": "Pedro barros",
                    "email": "pedrobarros2@gmail.com",
                    "telefone": "1452463875",
                    "cpf": "66853422015"
                }
                """;

        when(clienteService.atualizarCliente(eq(1L), any(ClienteRequest.class)))
                .thenReturn(Optional.empty());


        mockMvc.perform(put("/clientes/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isNotFound());
    }
}

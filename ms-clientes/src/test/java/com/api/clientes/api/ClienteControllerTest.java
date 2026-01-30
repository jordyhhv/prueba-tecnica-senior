package com.api.clientes.api;

import com.api.clientes.api.dto.ClienteRequest;
import com.api.clientes.domain.Cliente;
import com.api.clientes.service.ClienteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = ClienteController.class)
class ClienteControllerTest {

  @Autowired MockMvc mvc;
  @Autowired ObjectMapper om;

  @MockBean ClienteService service;

  @Test
  void create_shouldReturn201() throws Exception {
    UUID id = UUID.randomUUID();
    Cliente saved = new Cliente(id, "Jose Lema", "M", 30, "171717", "Otavalo", "0982", "1234", true);

    when(service.create(ArgumentMatchers.any(Cliente.class))).thenReturn(saved);

    ClienteRequest req = new ClienteRequest("Jose Lema","M",30,"171717","Otavalo","0982","1234",true);

    mvc.perform(post("/clientes")
            .contentType(MediaType.APPLICATION_JSON)
            .content(om.writeValueAsString(req)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.clienteId").value(id.toString()))
        .andExpect(jsonPath("$.identificacion").value("171717"));
  }
}

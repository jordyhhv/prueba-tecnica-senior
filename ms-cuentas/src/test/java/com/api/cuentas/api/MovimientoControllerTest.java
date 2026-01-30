package com.api.cuentas.api;

import com.api.cuentas.exception.SaldoNoDisponibleException;
import com.api.cuentas.service.MovimientoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = MovimientoController.class)
class MovimientoControllerTest {

  @Autowired MockMvc mvc;
  @Autowired ObjectMapper om;

  @MockBean MovimientoService service;

  @Test
  void create_shouldReturn409_whenSaldoNoDisponible() throws Exception {
    when(service.registrarMovimiento(any(LocalDate.class), anyString(), anyString(), any(BigDecimal.class)))
        .thenThrow(new SaldoNoDisponibleException("Saldo no disponible"));

    String body = "{\"fecha\":\"2022-02-10\",\"tipoMovimiento\":\"RETIRO\",\"valor\":-9999,\"numeroCuenta\":\"478758\"}";

    mvc.perform(post("/movimientos")
            .contentType(MediaType.APPLICATION_JSON)
            .content(body))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.message").value("Saldo no disponible"));
  }
}

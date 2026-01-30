package com.api.cuentas;

import com.api.cuentas.domain.Cuenta;
import com.api.cuentas.domain.TipoCuenta;
import com.api.cuentas.domain.ClienteRef;
import com.api.cuentas.repository.ClienteRefRepository;
import com.api.cuentas.repository.CuentaRepository;
import com.api.cuentas.repository.MovimientoRepository;
import com.api.cuentas.service.MovimientoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest
class MovimientosIntegrationTest {

  @Container
  static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
      .withDatabaseName("itdb")
      .withUsername("it")
      .withPassword("it");

  @DynamicPropertySource
  static void props(DynamicPropertyRegistry r) {
    r.add("spring.datasource.url", postgres::getJdbcUrl);
    r.add("spring.datasource.username", postgres::getUsername);
    r.add("spring.datasource.password", postgres::getPassword);
    r.add("spring.flyway.enabled", () -> true);
    // Deshabilita listener en tests si Rabbit no está; Spring AMQP intenta conectar si hay listeners.
    r.add("spring.rabbitmq.listener.simple.auto-startup", () -> false);
  }

  @Autowired ClienteRefRepository clienteRefRepo;
  @Autowired CuentaRepository cuentaRepo;
  @Autowired MovimientoRepository movRepo;
  @Autowired MovimientoService movimientoService;

  @Test
  void shouldPersistMovimientoAndUpdateSaldo() {
    UUID clienteId = UUID.randomUUID();
    clienteRefRepo.save(new ClienteRef(clienteId, "Mariane la Montalvo", "1717", true));

    cuentaRepo.save(new Cuenta("225487", TipoCuenta.CORRIENTE, new BigDecimal("100.00"), true, clienteId));

    var mov = movimientoService.registrarMovimiento(LocalDate.of(2022,2,10), "225487", "DEPOSITO", new BigDecimal("600.00"));
    assertNotNull(mov.getMovimientoId());

    var cuenta = cuentaRepo.findById("225487").orElseThrow();
    assertEquals(new BigDecimal("700.00"), cuenta.getSaldoActual());

    var movs = movRepo.findAll();
    assertEquals(1, movs.size());
    assertEquals(new BigDecimal("700.00"), movs.get(0).getSaldo());
  }
}

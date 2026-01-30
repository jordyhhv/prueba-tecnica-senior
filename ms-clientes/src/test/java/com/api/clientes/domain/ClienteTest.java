package com.api.clientes.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

  @Test
  void validate_shouldFail_whenEdadIsNegative() {
    Cliente c = new Cliente(null, "Jose Lema", "M", -1, "171717", "Dir", "099", "1234", true);
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, c::validate);
    assertTrue(ex.getMessage().toLowerCase().contains("edad"));
  }
}

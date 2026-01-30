package com.api.cuentas.repository;

import com.api.cuentas.domain.ClienteRef;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ClienteRefRepository extends JpaRepository<ClienteRef, UUID> {
  Optional<ClienteRef> findByIdentificacion(String identificacion);
}

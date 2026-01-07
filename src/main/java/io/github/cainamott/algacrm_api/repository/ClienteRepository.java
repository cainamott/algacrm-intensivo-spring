package io.github.cainamott.algacrm_api.repository;

import io.github.cainamott.algacrm_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, String> {
}

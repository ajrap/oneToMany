package com.prf.onetomany.repository;

import com.prf.onetomany.entity.VagaGaragem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Indica que esta classe é um repositório.
public interface VagaGaragemRepository extends JpaRepository<VagaGaragem, Long> {
    // Adicione métodos personalizados que não tem no JpaRepository, se necessário.
}
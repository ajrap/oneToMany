package com.prf.onetomany.repository;

import com.prf.onetomany.entity.Morador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Indica que esta classe é um repositório.
public interface MoradorRepository extends JpaRepository<Morador, Long> {
    // Adicione métodos personalizados que não tem no JpaRepository, se necessário.
}
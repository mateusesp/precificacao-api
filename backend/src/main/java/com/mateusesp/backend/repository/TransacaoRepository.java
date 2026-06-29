package com.mateusesp.backend.repository;

import com.mateusesp.backend.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
}

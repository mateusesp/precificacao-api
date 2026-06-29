package com.mateusesp.backend.repository;

import com.mateusesp.backend.model.Moeda;
import com.mateusesp.backend.model.TaxaCambio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TaxaCambioRepository extends JpaRepository<TaxaCambio, Long> {
    Optional<TaxaCambio> findTopByBaseMoedaAndDestinoMoedaOrderByEffectiveDateDesc(Moeda base, Moeda destino);
}

package com.mateusesp.backend.service;

import com.mateusesp.backend.model.Moeda;
import com.mateusesp.backend.model.TaxaCambio;
import com.mateusesp.backend.repository.TaxaCambioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Service
public class MoedaService {

    private final TaxaCambioRepository taxaCambioRepository;

    public MoedaService(TaxaCambioRepository taxaCambioRepository) {
        this.taxaCambioRepository = taxaCambioRepository;
    }

    public BigDecimal getTaxaCambio(Moeda moedaBase, Moeda moedaDestino) {
        if (moedaBase == moedaDestino) {
            return BigDecimal.ONE;
        }

        return taxaCambioRepository.findTopByBaseMoedaAndDestinoMoedaOrderByEffectiveDateDesc(moedaBase, moedaDestino)
                .map(TaxaCambio::getTaxa)
                .orElseThrow(() -> new IllegalArgumentException("Taxa de câmbio não encontrada para " + moedaBase + " -> " + moedaDestino));
    }

    @Transactional
    public TaxaCambio updateTaxaCambio(Moeda moedaBase, Moeda moedaDestino, BigDecimal taxa) {
        TaxaCambio taxaCambio = TaxaCambio.builder()
                .moedaBase(moedaBase)
                .moedaDestino(moedaDestino)
                .taxa(taxa)
                .effectiveDate(LocalDateTime.now(ZoneId.systemDefault()))
                .build();
        return taxaCambioRepository.save(taxaCambio);
    }
}

package com.mateusesp.backend.service.strategy;

import com.mateusesp.backend.model.RecebivelTipo;
import org.springframework.stereotype.Component;

@Component
public class PrecificacaoStrategyFactory {

    private final DuplicataPrecificacaoStrategy duplicataPricingStrategy;
    private final ChequePrecificacaoStrategy chequePricingStrategy;

    public PrecificacaoStrategyFactory(DuplicataPrecificacaoStrategy duplicataPricingStrategy, ChequePrecificacaoStrategy chequePricingStrategy) {
        this.duplicataPricingStrategy = duplicataPricingStrategy;
        this.chequePricingStrategy = chequePricingStrategy;
    }

    public PrecificacaoStrategy getStrategy(RecebivelTipo tipo) {
        return switch (tipo) {
            case DUPLICATA -> duplicataPricingStrategy;
            case CHEQUE -> chequePricingStrategy;
        };
    }
}

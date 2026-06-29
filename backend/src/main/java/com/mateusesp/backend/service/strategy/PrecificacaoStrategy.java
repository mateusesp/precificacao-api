package com.mateusesp.backend.service.strategy;

import com.mateusesp.backend.model.Recebivel;
import java.math.BigDecimal;

public interface PrecificacaoStrategy {
    
    /**
     * Calcula o deságio e retorna o amount presente do recebível.
     * Fórmula Base: Valor Presente = Valor Face / (1 + Taxa Base + Spread)^Prazo
     *
     * @param recebivel O recebível contendo amount face e vencimento.
     * @param taxaBase A taxa base aplicada (ex: CDI, Selic).
     * @return O amount presente calculado.
     */
    BigDecimal calculatePresentValue(Recebivel recebivel, BigDecimal taxaBase);
}

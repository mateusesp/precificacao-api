package com.mateusesp.backend.service.strategy;

import com.mateusesp.backend.model.Recebivel;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Component
public class ChequePrecificacaoStrategy implements PrecificacaoStrategy {

    private static final BigDecimal SPREAD = new BigDecimal("0.025"); // 2.5% a.m.

    @Override
    public BigDecimal calculatePresentValue(Recebivel recebivel, BigDecimal taxaBase) {
        BigDecimal valorBruto = recebivel.getValorBruto();
        long daysToMaturity = ChronoUnit.DAYS.between(LocalDate.now(), recebivel.getDataVencimento());
        
        if (daysToMaturity < 0) daysToMaturity = 0;
        
        BigDecimal prazoEmMeses = BigDecimal.valueOf(daysToMaturity).divide(BigDecimal.valueOf(30), 4, RoundingMode.HALF_UP);
        
        BigDecimal taxaTotal = BigDecimal.ONE.add(taxaBase).add(SPREAD);
        
        double divisorBase = Math.pow(taxaTotal.doubleValue(), prazoEmMeses.doubleValue());
        BigDecimal divisor = BigDecimal.valueOf(divisorBase);
        
        if (divisor.compareTo(BigDecimal.ZERO) == 0) {
            return valorBruto;
        }

        return valorBruto.divide(divisor, 4, RoundingMode.HALF_UP);
    }
}

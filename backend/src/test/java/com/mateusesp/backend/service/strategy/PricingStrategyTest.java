package com.mateusesp.backend.service.strategy;

import com.mateusesp.backend.model.Recebivel;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PricingStrategyTest {

    private final DuplicataPrecificacaoStrategy duplicataStrategy = new DuplicataPrecificacaoStrategy();
    private final ChequePrecificacaoStrategy chequeStrategy = new ChequePrecificacaoStrategy();

    @Test
    void testDuplicataPricingCalculation() {
        // Arrange
        Recebivel recebivel = new Recebivel();
        recebivel.setValorBruto(new BigDecimal("1000.00"));
        recebivel.setDataVencimento(LocalDate.now().plusDays(30)); // 1 month

        BigDecimal baseRate = new BigDecimal("0.01"); // 1%

        // Act
        BigDecimal presentValue = duplicataStrategy.calculatePresentValue(recebivel, baseRate);

        // Assert
        // Formula: VP = VF / (1 + 0.01 + 0.015)^1
        // Divisor = 1.025
        // VP = 1000 / 1.025 = 975.6098
        BigDecimal expectedVP = new BigDecimal("975.6098");
        assertEquals(expectedVP, presentValue);
    }

    @Test
    void testChequePricingCalculation() {
        // Arrange
        Recebivel recebivel = new Recebivel();
        recebivel.setValorBruto(new BigDecimal("1000.00"));
        recebivel.setDataVencimento(LocalDate.now().plusDays(60)); // 2 months

        BigDecimal baseRate = new BigDecimal("0.01"); // 1%

        // Act
        BigDecimal presentValue = chequeStrategy.calculatePresentValue(recebivel, baseRate);

        // Assert
        // Formula: VP = VF / (1 + 0.01 + 0.025)^2
        // Divisor = 1.035^2 = 1.071225
        // VP = 1000 / 1.071225 = 933.5107
        BigDecimal expectedVP = new BigDecimal("933.5107");
        assertEquals(expectedVP, presentValue);
    }

    @Test
    void testPastDueReceivableHasNoDiscountForTime() {
        // Se o título já venceu, consideramos prazo = 0 meses, logo VP = VF
        Recebivel recebivel = new Recebivel();
        recebivel.setValorBruto(new BigDecimal("1000.00"));
        recebivel.setDataVencimento(LocalDate.now().minusDays(10)); // Vencido há 10 dias

        BigDecimal baseRate = new BigDecimal("0.01");

        BigDecimal presentValue = duplicataStrategy.calculatePresentValue(recebivel, baseRate);

        assertTrue(new BigDecimal("1000.00").compareTo(presentValue) == 0, "Expected VP to equal 1000.00");
    }
}

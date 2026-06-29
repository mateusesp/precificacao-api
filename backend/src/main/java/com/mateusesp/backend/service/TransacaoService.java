package com.mateusesp.backend.service;

import com.mateusesp.backend.model.*;
import com.mateusesp.backend.repository.RecebivelRepository;
import com.mateusesp.backend.repository.TransacaoRepository;
import com.mateusesp.backend.service.strategy.PrecificacaoStrategy;
import com.mateusesp.backend.service.strategy.PrecificacaoStrategyFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class TransacaoService {

    private final PrecificacaoStrategyFactory pricingStrategyFactory;
    private final MoedaService moedaService;
    private final RecebivelRepository recebivelRepository;
    private final TransacaoRepository transacaoRepository;

    public TransacaoService(PrecificacaoStrategyFactory pricingStrategyFactory,
                              MoedaService moedaService,
                              RecebivelRepository recebivelRepository,
                              TransacaoRepository transacaoRepository) {
        this.pricingStrategyFactory = pricingStrategyFactory;
        this.moedaService = moedaService;
        this.recebivelRepository = recebivelRepository;
        this.transacaoRepository = transacaoRepository;
    }

    @Transactional
    public Transacao processarRecebivel(Recebivel recebivel, Moeda moedaPagamento, BigDecimal taxaBase) {
        // Salva o recebível
        Recebivel savedRecebivel = recebivelRepository.save(recebivel);

        // 1. Aplica o deságio baseado no tipo do recebível
        PrecificacaoStrategy strategy = pricingStrategyFactory.getStrategy(savedRecebivel.getTipo());
        BigDecimal presentValue = strategy.calculatePresentValue(savedRecebivel, taxaBase);
        BigDecimal discountValue = savedRecebivel.getValorBruto().subtract(presentValue);

        // 2. Aplica conversão cambial se necessário
        BigDecimal appliedTaxaCambio = BigDecimal.ONE;
        BigDecimal netValue = presentValue;

        if (savedRecebivel.getMoeda() != moedaPagamento) {
            appliedTaxaCambio = moedaService.getTaxaCambio(savedRecebivel.getMoeda(), moedaPagamento);
            netValue = presentValue.multiply(appliedTaxaCambio).setScale(4, RoundingMode.HALF_UP);
            // Também convertemos o deságio para a moeda de pagamento caso se queira ter uma base comum? 
            // O requisito pede deságio baseado na regra, mas normalmente registra-se na moeda de pagamento. 
            // Vamos converter o deságio para a moeda de pagamento também para o registro.
            discountValue = discountValue.multiply(appliedTaxaCambio).setScale(4, RoundingMode.HALF_UP);
        }

        // 3. Registra a transação
        Transacao transacao = Transacao.builder()
                .recebivel(savedRecebivel)
                .discountValue(discountValue)
                .netValue(netValue)
                .moedaPagamento(moedaPagamento)
                .appliedTaxaCambio(appliedTaxaCambio)
                .status(TransacaoStatus.COMPLETED)
                .build();

        return transacaoRepository.save(transacao);
    }
}

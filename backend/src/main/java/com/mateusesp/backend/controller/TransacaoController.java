package com.mateusesp.backend.controller;

import com.mateusesp.backend.dto.ProcessarRecebivelRequest;
import com.mateusesp.backend.model.Recebivel;
import com.mateusesp.backend.model.Transacao;
import com.mateusesp.backend.service.TransacaoService;
import com.mateusesp.backend.service.TransacaoQueryService;
import com.mateusesp.backend.dto.TransacaoResumoDTO;
import com.mateusesp.backend.model.Moeda;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transacaos")
public class TransacaoController {

    private final TransacaoService transacaoService;
    private final TransacaoQueryService transacaoQueryService;

    public TransacaoController(TransacaoService transacaoService, TransacaoQueryService transacaoQueryService) {
        this.transacaoService = transacaoService;
        this.transacaoQueryService = transacaoQueryService;
    }

    @PostMapping("/processar")
    public ResponseEntity<Transacao> processarRecebivel(@RequestBody ProcessarRecebivelRequest request) {
        Recebivel recebivel = Recebivel.builder()
                .nomeCedente(request.getNomeCedente())
                .valorBruto(request.getValorBruto())
                .dataVencimento(request.getDataVencimento())
                .tipo(request.getTipo())
                .moeda(request.getMoedaBase())
                .build();

        Transacao transacao = transacaoService.processarRecebivel(
                recebivel,
                request.getMoedaPagamento(),
                request.getTaxaBase()
        );

        return ResponseEntity.ok(transacao);
    }

    @GetMapping("/extract")
    public ResponseEntity<List<TransacaoResumoDTO>> getExtract(
            @RequestParam(required = false) String nomeCedente,
            @RequestParam(required = false) Moeda moedaPagamento,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        
        List<TransacaoResumoDTO> extract = transacaoQueryService.getExtract(nomeCedente, moedaPagamento, startDate, endDate);
        return ResponseEntity.ok(extract);
    }
}

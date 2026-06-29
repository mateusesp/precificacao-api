package com.mateusesp.backend.controller;

import com.mateusesp.backend.dto.TaxaCambioRequest;
import com.mateusesp.backend.model.TaxaCambio;
import com.mateusesp.backend.service.MoedaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/currencies")
public class MoedaController {

    private final MoedaService moedaService;

    public MoedaController(MoedaService moedaService) {
        this.moedaService = moedaService;
    }

    @PostMapping("/taxas")
    public ResponseEntity<TaxaCambio> updateTaxa(@RequestBody TaxaCambioRequest request) {
        TaxaCambio updated = moedaService.updateTaxaCambio(
                request.getMoedaBase(),
                request.getMoedaDestino(),
                request.getTaxa()
        );
        return ResponseEntity.ok(updated);
    }
}

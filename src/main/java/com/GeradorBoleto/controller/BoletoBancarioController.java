package com.GeradorBoleto.controller;

import com.GeradorBoleto.dto.BoletoBancarioDTO;
import com.GeradorBoleto.service.BoletoBancarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/boletos")
public class BoletoBancarioController {

    private final BoletoBancarioService service;

    public BoletoBancarioController(BoletoBancarioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Object> getAllBoletos() {
        return service.getBoletos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getBoletoById(@PathVariable Long id) {
        return service.getByIdBoletos(id);
    }

    @PostMapping
    public ResponseEntity<Object> createBoleto(@Valid @RequestBody BoletoBancarioDTO boletoDTO) {
        return service.createBoleto(boletoDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteBoleto(@PathVariable Long id) {
        return service.deleteBoleto(id);
    }
}

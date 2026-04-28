package com.example.calculadora.controller;

import com.example.calculadora.dto.ConcretoRequest;
import com.example.calculadora.dto.ConcretoResponse;
import com.example.calculadora.dto.TijoloRequest;
import com.example.calculadora.dto.TijoloResponse;
import com.example.calculadora.service.MaterialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/materiais")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @PostMapping("/concreto")
    public ResponseEntity<ConcretoResponse> calcularConcreto(@RequestBody ConcretoRequest request) {
        return ResponseEntity.ok(materialService.calcularVolumeConcreto(request));
    }

    @PostMapping("/tijolos")
    public ResponseEntity<TijoloResponse> calcularTijolos(@RequestBody TijoloRequest request) {
        return ResponseEntity.ok(materialService.calcularQuantidadeTijolos(request));
    }
}
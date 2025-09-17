package com.prf.onetomany.controller;

import com.prf.onetomany.entity.VagaGaragem;
import com.prf.onetomany.service.VagaGaragemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vagas-garagem")
public class VagaGaragemController {

    @Autowired
    private VagaGaragemService vagaGaragemService;

    @PostMapping
    public ResponseEntity<VagaGaragem> createVagaGaragem(@RequestBody VagaGaragem vagaGaragem) {
        VagaGaragem createdVagaGaragem = vagaGaragemService.createVagaGaragem(vagaGaragem);
        return new ResponseEntity<>(createdVagaGaragem, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<VagaGaragem>> listarVagasComMoradores() {
        List<VagaGaragem> vagasGaragem = vagaGaragemService.listarVagasComMoradores();
        return new ResponseEntity<>(vagasGaragem, HttpStatus.OK);
    }
}

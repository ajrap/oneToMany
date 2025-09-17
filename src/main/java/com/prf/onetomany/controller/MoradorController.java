package com.prf.onetomany.controller;

import com.prf.onetomany.entity.Morador;
import com.prf.onetomany.service.MoradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/moradores")
public class
MoradorController {

    @Autowired
    private MoradorService moradorService;

    @PostMapping
    public ResponseEntity<Morador> createMorador(@RequestBody Morador morador) {
        Morador createdMorador = moradorService.createMorador(morador);
        return new ResponseEntity<>(createdMorador, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Morador>> getAllMoradores() {
        List<Morador> moradores = moradorService.getAllMoradores();
        return new ResponseEntity<>(moradores, HttpStatus.OK);
    }

    @PutMapping("/{moradorId}/associar-vaga/{vagaGaragemId}")
    public ResponseEntity<Morador> associarVagaAMorador(
            @PathVariable Long moradorId,
            @PathVariable Long vagaGaragemId
    ) {
        Morador morador = moradorService.associarVagaAMorador(moradorId, vagaGaragemId);
        return new ResponseEntity<>(morador, HttpStatus.OK);
    }
}



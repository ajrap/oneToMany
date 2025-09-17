package com.prf.onetomany.service;

import com.prf.onetomany.entity.Morador;
import com.prf.onetomany.entity.VagaGaragem;
import com.prf.onetomany.exception.MoradorNotFoundException;
import com.prf.onetomany.exception.VagaGaragemNotFoundException;
import com.prf.onetomany.repository.MoradorRepository;
import com.prf.onetomany.repository.VagaGaragemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // Indica que esta classe é um serviço.
public class MoradorService {

    @Autowired // Injeta uma instância de MoradorRepository aqui.
    private MoradorRepository moradorRepository;

    @Autowired // Injeta uma instância de VagaGaragemRepository aqui.
    private VagaGaragemRepository vagaGaragemRepository;

    @Transactional // Indica que este método é uma transação no banco de dados.
    public Morador createMorador(Morador morador) {
        if (morador.getVagasGaragem() != null) {
            morador.getVagasGaragem().forEach(vagaGaragem -> vagaGaragem.setMorador(morador));
        }
        return moradorRepository.save(morador);
    }

    public List<Morador> getAllMoradores() {
        return moradorRepository.findAll();
    }

    @Transactional // Indica que este método é uma transação no banco de dados.
    public Morador associarVagaAMorador(Long moradorId, Long vagaGaragemId) {
        Morador morador = moradorRepository.findById(moradorId)
                .orElseThrow(() -> new MoradorNotFoundException("Morador não encontrado: " + moradorId));

        VagaGaragem vagaGaragem = vagaGaragemRepository.findById(vagaGaragemId)
                .orElseThrow(() -> new VagaGaragemNotFoundException("Vaga de garagem não encontrada: " + vagaGaragemId));

        morador.getVagasGaragem().add(vagaGaragem);
        vagaGaragem.setMorador(morador);

        return moradorRepository.save(morador);
    }
}

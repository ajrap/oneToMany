package com.prf.onetomany.service;

import com.prf.onetomany.entity.VagaGaragem;
import com.prf.onetomany.repository.VagaGaragemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service // Indica que esta classe é um serviço.
public class VagaGaragemService {

    @Autowired // Injeta uma instância de VagaGaragemRepository aqui.
    private VagaGaragemRepository vagaGaragemRepository;

    @Transactional // Indica que este método é uma transação no banco de dados.
    public VagaGaragem createVagaGaragem(VagaGaragem vagaGaragem) {
        return vagaGaragemRepository.save(vagaGaragem);
    }

    public List<VagaGaragem> listarVagasComMoradores() {
        return vagaGaragemRepository.findAll();
    }
}


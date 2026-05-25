package br.mackenzie.mackwallet.service;

import br.mackenzie.mackwallet.model.Transacao;
import br.mackenzie.mackwallet.repository.TransacaoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor


public class TransacaoService {
    @Autowired
    private final TransacaoRepository transacaoRepository;

    public List<Transacao> findAll() {
        return transacaoRepository.findAll();
    }

    public Transacao findById(Long id) {
        Transacao transacao = transacaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transação não encontrada com id: " + id));
        return transacao;
    }

    public Transacao save(Transacao transacao) {
        return transacaoRepository.save(transacao);
    }

    public Transacao update(Transacao transacao) {
        return  transacaoRepository.save(transacao);
    }

    public void deleteById(Long id) {
        transacaoRepository.deleteById(id);
    }
}
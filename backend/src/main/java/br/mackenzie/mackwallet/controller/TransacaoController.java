package br.mackenzie.mackwallet.controller;

import br.mackenzie.mackwallet.Exceptions.ValorInvalidoException;
import br.mackenzie.mackwallet.dto.TransacaoDTO;
import br.mackenzie.mackwallet.model.Despesa;
import br.mackenzie.mackwallet.model.Receita;
import br.mackenzie.mackwallet.model.Transacao;
import br.mackenzie.mackwallet.service.TransacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/transacoes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class TransacaoController {
    @Autowired
    private final TransacaoService transacaoService;

    @GetMapping
    public ResponseEntity<List<TransacaoDTO>> findAll() {
        List<Transacao> transacoes = transacaoService.findAll();
        List<TransacaoDTO> listaDto = new ArrayList<>();

        for (Transacao ty : transacoes) {
            String tipo = (ty instanceof Receita) ? "RECEITA" : "DESPESA";

            TransacaoDTO dto = new TransacaoDTO(ty.getId(), ty.getDescricao(), ty.getValor(), ty.getData(), tipo);
            listaDto.add(dto);
        }
        return ResponseEntity.ok(listaDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransacaoDTO> findById(@PathVariable Long id) {
        Transacao t = transacaoService.findById(id);
        String tipo = (t instanceof Receita) ? "RECEITA" : "DESPESA";
        TransacaoDTO dto =  new TransacaoDTO(id, t.getDescricao(), t.getValor(), t.getData(), tipo);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<TransacaoDTO> save(@RequestBody TransacaoDTO dto) throws Exception {
        Transacao novaTransacao;

        if(dto.tipo().equalsIgnoreCase("RECEITA")) {
            novaTransacao = new Receita(dto.descricao(), dto.valor(), dto.data());
        } else {
            novaTransacao = new Despesa(dto.descricao(), dto.valor(), dto.data());
        }

        Transacao transacaoSave = transacaoService.save(novaTransacao);
        TransacaoDTO dtoResponse = new TransacaoDTO(transacaoSave.getId(), dto.descricao(), dto.valor(), dto.data(), dto.tipo());

        return ResponseEntity.ok(dtoResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransacaoDTO> update(@PathVariable Long id, @RequestBody TransacaoDTO dto) throws Exception {
        Transacao transacaoExisting = transacaoService.findById(id);

        transacaoExisting.setDescricao(dto.descricao());
        transacaoExisting.setValor(dto.valor());
        transacaoExisting.setData(dto.data());

        Transacao transacaoUpdate = transacaoService.update(transacaoExisting);
        String tipo = (transacaoUpdate instanceof Receita) ? "RECEITA" : "DESPESA";
        TransacaoDTO dtoResponse = new TransacaoDTO(transacaoUpdate.getId(), transacaoUpdate.getDescricao(), transacaoUpdate.getValor(), transacaoUpdate.getData(), tipo);

        return ResponseEntity.ok(dtoResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        transacaoService.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
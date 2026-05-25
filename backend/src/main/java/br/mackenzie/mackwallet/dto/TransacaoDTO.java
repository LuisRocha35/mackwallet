package br.mackenzie.mackwallet.dto;

public record TransacaoDTO(
        Long id,
        String descricao,
        double valor,
        String data,
        String tipo
) {

}

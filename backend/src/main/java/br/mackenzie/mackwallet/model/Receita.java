package br.mackenzie.mackwallet.model;

import br.mackenzie.mackwallet.Exceptions.ValorInvalidoException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("RECEITA")

public class Receita extends Transacao implements Tributavel{

    public Receita() { }
    public Receita(String descricao, double valor, String data) throws ValorInvalidoException {
        super(descricao, valor, data);
    }

    @Column(nullable = false)
    @Override
    public double calcularImposto() {
        return getValor() * 0.10;
    }
    @Override
    public void exibirDetalhes() {
        double imposto = calcularImposto();
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Valor: R$ " + String.format("%.2f", getValor()));
        System.out.println("Data: " + getData());
        System.out.println("Imposto (10%): R$ " + String.format("%.2f", imposto));
    }
}
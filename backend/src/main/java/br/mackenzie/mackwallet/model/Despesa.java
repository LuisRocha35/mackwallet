package br.mackenzie.mackwallet.model;


import br.mackenzie.mackwallet.Exceptions.ValorInvalidoException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("DESPESA")

public class Despesa extends Transacao {

    public Despesa() {}
    public Despesa(String descricao, double valor, String data) throws ValorInvalidoException {
        super(descricao, valor, data);
    }

    @Column(nullable = false)
    @Override
    public void exibirDetalhes() {
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Valor: -R$ " + String.format("%.2f", getValor()));
        System.out.println("Data: " + getData());
    }
}

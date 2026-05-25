package br.mackenzie.mackwallet.model;


import br.mackenzie.mackwallet.Exceptions.ValorInvalidoException;
import jakarta.persistence.*;
import jdk.jfr.Enabled;

import java.io.Serializable;


@Entity
@Table(name = "transacoes")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo")
public abstract class Transacao implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;
    private double valor;
    private String data;

    public Transacao() { }

    public Transacao(String descricao, double valor, String data) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("=== O valor da transação deve ser maior que zero. ===");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("=== A descrição não pode ser vazia ===");
        }
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }

    public Long getId() { return id; }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public abstract void exibirDetalhes();

}

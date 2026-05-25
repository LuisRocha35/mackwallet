package br.mackenzie.mackwallet;

import br.mackenzie.mackwallet.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

public class Program {
    @Autowired
    TransacaoRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(Program.class, args);
    }
}
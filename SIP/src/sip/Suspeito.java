package sip;

import java.time.LocalDate;

public class Suspeito {

    private int idSuspeito;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public Suspeito(int idSuspeito, String nome,
                    String cpf, LocalDate dataNascimento) {
        this.idSuspeito = idSuspeito;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public int getIdSuspeito() {
        return idSuspeito;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}

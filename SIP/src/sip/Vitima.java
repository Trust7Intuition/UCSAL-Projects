package sip;

public class Vitima {

    private int idVitima;
    private String nome;
    private String cpf;
    private String contato;

    public Vitima(int idVitima, String nome,
                  String cpf, String contato) {
        this.idVitima = idVitima;
        this.nome = nome;
        this.cpf = cpf;
        this.contato = contato;
    }

    public int getIdVitima() {
        return idVitima;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getContato() {
        return contato;
    }
}

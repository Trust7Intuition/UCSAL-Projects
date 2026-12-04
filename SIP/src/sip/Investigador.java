package sip;

public class Investigador {

    private int idInvestigador;
    private String nome;
    private String cargo;
    private String statusCadastro;

    public Investigador(int idInvestigador, String nome,
                        String cargo, String statusCadastro) {
        this.idInvestigador = idInvestigador;
        this.nome = nome;
        this.cargo = cargo;
        this.statusCadastro = statusCadastro;
    }

    public int getIdInvestigador() {
        return idInvestigador;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public String getStatusCadastro() {
        return statusCadastro;
    }
}

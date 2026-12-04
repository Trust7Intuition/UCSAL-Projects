package sip;

public class CasoSuspeito {

    private int idCaso;
    private int idSuspeito;
    private String statusInvestigacao;

    public CasoSuspeito(int idCaso, int idSuspeito,
                        String statusInvestigacao) {
        this.idCaso = idCaso;
        this.idSuspeito = idSuspeito;
        this.statusInvestigacao = statusInvestigacao;
    }

    public int getIdCaso() {
        return idCaso;
    }

    public int getIdSuspeito() {
        return idSuspeito;
    }

    public String getStatusInvestigacao() {
        return statusInvestigacao;
    }
}

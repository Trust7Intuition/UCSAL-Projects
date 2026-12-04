package sip;

public class CasoVitima {

    private int idCaso;
    private int idVitima;
    private String tipoDano;

    public CasoVitima(int idCaso, int idVitima, String tipoDano) {
        this.idCaso = idCaso;
        this.idVitima = idVitima;
        this.tipoDano = tipoDano;
    }

    public int getIdCaso() {
        return idCaso;
    }

    public int getIdVitima() {
        return idVitima;
    }

    public String getTipoDano() {
        return tipoDano;
    }
}

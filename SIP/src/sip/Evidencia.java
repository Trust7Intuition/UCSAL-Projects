package sip;

import java.time.LocalDate;

public class Evidencia {

    private int idEvidencia;
    private String codigoTombamento;
    private String descricao;
    private LocalDate dataColeta;
    private int idCaso;

    public Evidencia(int idEvidencia, String codigoTombamento,
                     String descricao, LocalDate dataColeta, int idCaso) {

        this.idEvidencia = idEvidencia;
        this.codigoTombamento = codigoTombamento;
        this.descricao = descricao;
        this.dataColeta = dataColeta;
        this.idCaso = idCaso;
    }

    public int getIdEvidencia() {
        return idEvidencia;
    }

    public String getCodigoTombamento() {
        return codigoTombamento;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataColeta() {
        return dataColeta;
    }

    public int getIdCaso() {
        return idCaso;
    }
}

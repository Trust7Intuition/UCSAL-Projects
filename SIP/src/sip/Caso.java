package sip;

import java.time.LocalDate;

public class Caso {

    private int idCaso;
    private String titulo;
    private LocalDate dataAbertura;
    private String status;

    public Caso(int idCaso, String titulo,
                LocalDate dataAbertura, String status) {
        this.idCaso = idCaso;
        this.titulo = titulo;
        this.dataAbertura = dataAbertura;
        this.status = status;
    }

    public int getIdCaso() {
        return idCaso;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public String getStatus() {
        return status;
    }
}

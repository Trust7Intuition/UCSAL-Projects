package sip;

import java.time.LocalDate;

public class InvestigadorCaso {

    private int idInvestigador;
    private int idCaso;
    private LocalDate dataAtribuicao;

    public InvestigadorCaso(int idInvestigador, int idCaso,
                            LocalDate dataAtribuicao) {
        this.idInvestigador = idInvestigador;
        this.idCaso = idCaso;
        this.dataAtribuicao = dataAtribuicao;
    }

    public int getIdInvestigador() {
        return idInvestigador;
    }

    public int getIdCaso() {
        return idCaso;
    }

    public LocalDate getDataAtribuicao() {
        return dataAtribuicao;
    }
}

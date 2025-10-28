package person.model;

import java.sql.Timestamp;

public class Prevoz {
    private final int prevozId;
    private int brojPrevoza;
    private String vrstaPrevoza;
    private int planeta;
    private Timestamp datumVremePolaska;

    public Prevoz(int prevozId, Timestamp datumVremePolaska, String vrstaPrevoza, int brojPrevoza, int planeta) {
        this.prevozId = prevozId;
        this.datumVremePolaska = datumVremePolaska;
        this.vrstaPrevoza = vrstaPrevoza;
        this.brojPrevoza = brojPrevoza;
        this.planeta = planeta;
    }

    public int getPrevozId() {
        return prevozId;
    }

    public Timestamp getDatumVremePolaska() {
        return datumVremePolaska;
    }

    public void setDatumVremePolaska(Timestamp datumVremePolaska) {
        this.datumVremePolaska = datumVremePolaska;
    }

    public int getPlaneta() {
        return planeta;
    }

    public void setPlaneta(int planeta) {
        this.planeta = planeta;
    }

    public String getVrstaPrevoza() {
        return vrstaPrevoza;
    }

    public void setVrstaPrevoza(String vrstaPrevoza) {
        this.vrstaPrevoza = vrstaPrevoza;
    }

    public int getBrojPrevoza() {
        return brojPrevoza;
    }

    public void setBrojPrevoza(int brojPrevoza) {
        this.brojPrevoza = brojPrevoza;
    }
}

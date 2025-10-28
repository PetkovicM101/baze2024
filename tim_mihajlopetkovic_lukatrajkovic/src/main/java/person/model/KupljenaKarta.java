package person.model;

public class KupljenaKarta {
    private int kupljenaId;
    private int brojKarte;
    private int vlasnikKarte;
    private String destinacija;

    public KupljenaKarta(int kupljenaId, String destinacija, int vlasnikKarte, int brojKarte) {
        this.kupljenaId = kupljenaId;
        this.destinacija = destinacija;
        this.vlasnikKarte = vlasnikKarte;
        this.brojKarte = brojKarte;
    }

    public int getKupljenaId() {
        return kupljenaId;
    }

    public void setKupljenaId(int kupljenaId) {
        this.kupljenaId = kupljenaId;
    }

    public String getDestinacija() {
        return destinacija;
    }

    public void setDestinacija(String destinacija) {
        this.destinacija = destinacija;
    }

    public int getVlasnikKarte() {
        return vlasnikKarte;
    }

    public void setVlasnikKarte(int vlasnikKarte) {
        this.vlasnikKarte = vlasnikKarte;
    }

    public int getBrojKarte() {
        return brojKarte;
    }

    public void setBrojKarte(int brojKarte) {
        this.brojKarte = brojKarte;
    }
}

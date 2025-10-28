package person.model;

public class Stanovi {
    private final int stanoviId;
    private String nazivStana;
    private int brojStanova;
    private int kvadratura;
    private int planeta;

    public Stanovi(int stanoviId, int kvadratura, String nazivStana, int brojStanova, int planeta) {
        this.stanoviId = stanoviId;
        this.kvadratura = kvadratura;
        this.nazivStana = nazivStana;
        this.brojStanova = brojStanova;
        this.planeta = planeta;
    }

    public int getStanoviId() {
        return stanoviId;
    }

    public int getPlaneta() {
        return planeta;
    }

    public void setPlaneta(int planeta) {
        this.planeta = planeta;
    }

    public int getBrojStanova() {
        return brojStanova;
    }

    public void setBrojStanova(int brojStanova) {
        this.brojStanova = brojStanova;
    }

    public int getKvadratura() {
        return kvadratura;
    }

    public void setKvadratura(int kvadratura) {
        this.kvadratura = kvadratura;
    }

    public String getNazivStana() {
        return nazivStana;
    }

    public void setNazivStana(String nazivStana) {
        this.nazivStana = nazivStana;
    }
}

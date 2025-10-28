package person.model;

public class Planeta {
    private final int planetaId;
    private int udaljenostOdZvezda;
    private int najnizaTemperatura;
    private int najvisaTemperatura;
    private int kiseonik;
    private double maksimalnaVisinaAtmosfere;
    private int brojPreminulih;
    private String naziv;
    private int gas;

    public Planeta(int planetaId, int udaljenostOdZvezda, int najnizaTemperatura,
                   int najvisaTemperatura, int kiseonik, int maksimalnaVisinaAtmosfere,
                   int brojPreminulih, String naziv, int gas) {
        this.planetaId = planetaId;
        this.udaljenostOdZvezda = udaljenostOdZvezda;
        this.najnizaTemperatura = najnizaTemperatura;
        this.najvisaTemperatura = najvisaTemperatura;
        this.kiseonik = kiseonik;
        this.maksimalnaVisinaAtmosfere = maksimalnaVisinaAtmosfere;
        this.brojPreminulih = brojPreminulih;
        this.naziv = naziv;
        this.gas = gas;
    }

    public int getPlanetaId() {
        return planetaId;
    }

    public int getUdaljenostOdZvezda() {
        return udaljenostOdZvezda;
    }

    public void setUdaljenostOdZvezda(int udaljenostOdZvezda) {
        this.udaljenostOdZvezda = udaljenostOdZvezda;
    }

    public int getNajnizaTemperatura() {
        return najnizaTemperatura;
    }

    public void setNajnizaTemperatura(int najnizaTemperatura) {
        this.najnizaTemperatura = najnizaTemperatura;
    }

    public int getNajvisaTemperatura() {
        return najvisaTemperatura;
    }

    public void setNajvisaTemperatura(int najvisaTemperatura) {
        this.najvisaTemperatura = najvisaTemperatura;
    }

    public int getKiseonik() {
        return kiseonik;
    }

    public void setKiseonik(int kiseonik) {
        this.kiseonik = kiseonik;
    }

    public double getMaksimalnaVisinaAtmosfere() {
        return maksimalnaVisinaAtmosfere;
    }

    public void setMaksimalnaVisinaAtmosfere(double maksimalnaVisinaAtmosfere) {
        this.maksimalnaVisinaAtmosfere = maksimalnaVisinaAtmosfere;
    }

    public int getBrojPreminulih() {
        return brojPreminulih;
    }

    public void setBrojPreminulih(int brojPreminulih) {
        this.brojPreminulih = brojPreminulih;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public int getGas() {
        return gas;
    }

    public void setGas(int gas) {
        this.gas = gas;
    }
}

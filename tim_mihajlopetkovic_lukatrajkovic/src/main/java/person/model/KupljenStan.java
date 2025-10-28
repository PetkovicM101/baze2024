package person.model;

import java.util.ArrayList;
import java.util.List;

public class KupljenStan {
    private  final  int kupljenStanId;
    private int kvadratura;
    private String nazivObjekta;
    private int vlasnik;
    public KupljenStan(int kupljenStanId, int kvadratura, String nazivObjekta, int vlasnik_id ) {
        this.kupljenStanId =kupljenStanId;
        this.kvadratura = kvadratura;
        this.nazivObjekta = nazivObjekta;
        this.vlasnik = vlasnik_id;

    }


    public int getKupljenStanId() {
        return kupljenStanId;
    }

    public int getKvadratura() {
        return kvadratura;
    }

    public void setKvadratura(int kvadratura) {
        this.kvadratura = kvadratura;
    }

    public String getNazivObjekta() {
        return nazivObjekta;
    }

    public void setNazivObjekta(String nazivObjekta) {
        this.nazivObjekta = nazivObjekta;
    }

    public int getVlasnik() {
        return vlasnik;
    }

    public void setVlasnik(int vlasnik) {
        this.vlasnik = vlasnik;
    }
}

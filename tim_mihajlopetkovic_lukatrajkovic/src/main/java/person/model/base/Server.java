package person.model.base;

import person.model.*;
import person.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Server {

    public static final Server SERVER = new Server();

    private final List<Person> people = new ArrayList<>();
    private final List<Planeta> planete = new ArrayList<>();
    private final List<Stanovi> stanovi = new ArrayList<>();
    private final List<Prevoz> prevoz = new ArrayList<>();
    private final List<KupljenStan> kupljenStan = new ArrayList<>();
    private final List<KupljenaKarta> kupljenaKartaList = new ArrayList<>();
    private Server() {

        //this.setPeople(JDBCUtils.selectAllFromPerson());
        this.setPlanete(JDBCUtils.getAllPlanete());
        //this.setStanovi(JDBCUtils.getAllStanovi());
        //this.setPrevoz(JDBCUtils.getAllPrevozi());
    }

    public List<KupljenaKarta> getKupljenaKartaList() {
        return kupljenaKartaList;
    }
    public void setKupljenaKarta(Collection<KupljenaKarta> kupljenaKarta) {
        this.kupljenaKartaList.clear();
        this.kupljenaKartaList.addAll(kupljenaKarta);
    }
    public List<Person> getPeople() {
        return people;
    }

    public void setPeople(Collection<Person> people) {
        this.people.clear();
        this.people.addAll(people);
    }

    public List<Prevoz> getPrevoz() {
        return prevoz;
    }
    public void setPrevoz(Collection<Prevoz> prevoz) {
        this.prevoz.clear();
        this.prevoz.addAll(prevoz);
    }
    public List<Stanovi> getStanovi() {
        return stanovi;
    }
    public void setStanovi(Collection<Stanovi> stanovi) {
    this.stanovi.clear();
    this.stanovi.addAll(stanovi);
    }
    public List<Planeta> getPlanete() {
        return planete;
    }

    public void setPlanete(Collection<Planeta> planete) {
        this.planete.clear();
        this.planete.addAll(planete);
    }
    public List<KupljenStan> getKupljenStan() {
        return kupljenStan;
    }
    public void setKupljenStan(Collection<KupljenStan> kupljenStan) {
        this.kupljenStan.clear();
        this.kupljenStan.addAll(kupljenStan);
    }
}

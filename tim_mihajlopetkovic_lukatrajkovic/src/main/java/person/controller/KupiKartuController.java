package person.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import person.model.KupljenaKarta;
import person.model.Person;
import person.model.Planeta;
import person.model.Prevoz;
import person.model.base.Server;
import person.model.utility.JDBCUtils;
import person.view.MainView;
import person.view.OdabirPlanetaView;
import person.view.OdabirPrevozaView;
import person.view.PregledKupljenihView;

import java.util.List;

public class KupiKartuController implements EventHandler<ActionEvent> {
    private OdabirPrevozaView odabirPrevozaView;
    private MainView mainView;
    Prevoz prevoz;
    OdabirPlanetaView odabirPlanetaView;
    Planeta planeta;
    public KupiKartuController(OdabirPrevozaView odabirPrevozaView) {
        this.odabirPrevozaView = odabirPrevozaView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        prevoz = odabirPrevozaView.getPrevozTableView().getSelectionModel().getSelectedItem();
        if(prevoz.getBrojPrevoza()>0){
            int kupljenaId= prevoz.getBrojPrevoza();
            int vlasnik = odabirPrevozaView.getId_korisnik();
            int brojKarte = prevoz.getBrojPrevoza();
            String destinacija = odabirPrevozaView.getLblPlaneta().getText();
            System.out.println(destinacija);

            JDBCUtils.insertIntoKupljenaKarta(kupljenaId,destinacija,vlasnik,brojKarte);

            JDBCUtils.updateKarte(prevoz.getPrevozId(), kupljenaId-1);

            List<KupljenaKarta> kupljenaKartaList = JDBCUtils.selectAllFromKupljenaKarta(odabirPrevozaView.getId_korisnik());
            Server.SERVER.setKupljenaKarta(kupljenaKartaList);

           // PregledKupljenihView pregledKupljenihView = new PregledKupljenihView();
          //  pregledKupljenihView.getKartaTableView().setItems(FXCollections.observableArrayList(kupljenaKartaList));
           // pregledKupljenihView.getKartaTableView().refresh();

            prevoz.setBrojPrevoza(prevoz.getBrojPrevoza()-1);
            odabirPrevozaView.getPrevozTableView().refresh();
        }
    }
}


package person.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import person.model.KupljenStan;
import person.model.Stanovi;
import person.model.base.Server;
import person.model.utility.JDBCUtils;
import person.view.OdabirStanovaView;
import person.view.PregledKupljenihView;

import java.util.ArrayList;
import java.util.List;

public class KupiStanController implements EventHandler<ActionEvent> {
    Stanovi stan;
    private OdabirStanovaView odabirStanovaView;

    public KupiStanController(OdabirStanovaView odabirStanovaView) {
        this.odabirStanovaView = odabirStanovaView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        stan = odabirStanovaView.getStanoviTable().getSelectionModel().getSelectedItem();
        if (stan.getBrojStanova()>0 && stan != null) {}

        int kupljenStanId = stan.getBrojStanova();
        String nazivObjekta = stan.getNazivStana().trim();
        int kvadratura = stan.getKvadratura();

        JDBCUtils.insertIntoKupljenStan(kupljenStanId, nazivObjekta, kvadratura,odabirStanovaView.getId_korisnik());

        JDBCUtils.updateStanoviBroj(stan.getStanoviId(), kupljenStanId-1);
        List<KupljenStan> kupljenStanList = JDBCUtils.selectAllFromKupljeniStanovi(odabirStanovaView.getId_korisnik());
        Server.SERVER.setKupljenStan(kupljenStanList);


     //   PregledKupljenihView pregledKupljenihView = new PregledKupljenihView();
     //   pregledKupljenihView.getKupljeniStanovi().setItems(FXCollections.observableArrayList(kupljenStanList));
     //   pregledKupljenihView.getKupljeniStanovi().refresh();


        stan.setBrojStanova(stan.getBrojStanova() - 1);
        odabirStanovaView.getStanoviTable().refresh();

        // Debugging: Print broj stanova after update
        System.out.println("Broj Stanova after update: " + stan.getBrojStanova());
    }

}

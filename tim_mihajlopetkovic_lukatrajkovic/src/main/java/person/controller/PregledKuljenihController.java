package person.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import person.model.KupljenStan;
import person.view.KupljenStanTable;
import person.view.MainView;
import person.view.PregledKupljenihView;

public class PregledKuljenihController implements EventHandler<ActionEvent> {
    private MainView mainView;
    KupljenStan kupljenStan;
    public PregledKuljenihController(MainView mainView) {
        this.mainView = mainView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        PregledKupljenihView pregledKupljenihView = new PregledKupljenihView(mainView.getId_korisnik());
        pregledKupljenihView.show();
    }
}

package person.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import person.model.Person;
import person.view.PocetniView;
import person.view.RegistrujView;

public class RegistrujController implements EventHandler<ActionEvent> {
    private PocetniView pocetniView;

    public RegistrujController(PocetniView pocetniView) {
        this.pocetniView = pocetniView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        RegistrujView registrujView  = new RegistrujView();
        registrujView.show();
        pocetniView.close();
    }
}

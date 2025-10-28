package person.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import person.view.MainView;
import person.view.OdabirPlanetaView;


public class OdaberiPlanetuAction implements EventHandler<ActionEvent> {
    private MainView mainView;

    public OdaberiPlanetuAction(MainView mainView) {
        this.mainView = mainView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        OdabirPlanetaView odabirPlanetaView = new OdabirPlanetaView(mainView.getId_korisnik());
        odabirPlanetaView.show();
    }
}

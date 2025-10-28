package person.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import person.view.MainView;
import person.view.OdabirPlanetaView;

public class NazadController implements EventHandler<ActionEvent> {
    private OdabirPlanetaView odabirPlanetaView;

    public NazadController(OdabirPlanetaView odabirPlanetaView) {
        this.odabirPlanetaView = odabirPlanetaView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        odabirPlanetaView.close();
    }
}

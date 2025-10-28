package person.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import person.model.Stanovi;
import person.model.utility.JDBCUtils;
import person.view.OdabirPlanetaView;
import person.view.OdabirStanovaView;

public class OdaberiStanController implements EventHandler<ActionEvent> {
    private OdabirPlanetaView odabirPlanetaView;

    public OdaberiStanController(OdabirPlanetaView odabirPlanetaView) {
        this.odabirPlanetaView = odabirPlanetaView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        if (odabirPlanetaView.getPlanetaTable().getSelectionModel().getSelectedItem() != null) {
            OdabirStanovaView odabirStanovaView = new OdabirStanovaView(odabirPlanetaView.getPlanetaTable().getSelectionModel().getSelectedItem().getPlanetaId(),odabirPlanetaView.getKorisnik_id());
            odabirStanovaView.show();
        }
    }
}

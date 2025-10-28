package person.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import person.model.Planeta;
import person.view.OdabirPlanetaView;
import person.view.OdabirPrevozaView;

public class OdaberiPrevozController implements EventHandler<ActionEvent> {
    private OdabirPlanetaView odabirPlanetaView;
    private Planeta planeta;

    public OdaberiPrevozController(OdabirPlanetaView odabirPlanetaView) {
        this.odabirPlanetaView = odabirPlanetaView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        if(odabirPlanetaView.getPlanetaTable().getSelectionModel().getSelectedItem() != null){
            planeta = odabirPlanetaView.getPlanetaTable().getSelectionModel().getSelectedItem();

            OdabirPrevozaView odabirPrevozaView = new OdabirPrevozaView(odabirPlanetaView.getPlanetaTable().getSelectionModel().getSelectedItem().getPlanetaId(),odabirPlanetaView.getKorisnik_id());
            odabirPrevozaView.getLblPlaneta().setText(planeta.getNaziv());
            odabirPrevozaView.show();
        }


    }
}



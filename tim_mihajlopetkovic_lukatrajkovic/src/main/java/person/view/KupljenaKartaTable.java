package person.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import person.model.KupljenStan;
import person.model.KupljenaKarta;

import java.util.List;

public class KupljenaKartaTable extends TableView<KupljenaKarta> {
    public KupljenaKartaTable(List<KupljenaKarta> kupljenaKarta) {
        super(FXCollections.observableArrayList(kupljenaKarta));

        TableColumn<KupljenaKarta, Integer> tcKupljenId = new TableColumn<>("ID");
        TableColumn<KupljenaKarta, Integer> tcBrojKarte = new TableColumn<>("Broj Karte");
        TableColumn<KupljenaKarta, String> tcDestinacija = new TableColumn<>("Destinacija");
        TableColumn<KupljenaKarta, Integer> tcVlasnik= new TableColumn<>("Vlasnik id");


        tcKupljenId.setCellValueFactory(new PropertyValueFactory<>("kupljenaId"));
        tcBrojKarte.setCellValueFactory(new PropertyValueFactory<>("brojKarte"));
        tcDestinacija.setCellValueFactory(new PropertyValueFactory<>("destinacija"));
        tcVlasnik.setCellValueFactory(new PropertyValueFactory<>("vlasnikKarte"));



        super.getColumns().add(tcKupljenId);
        super.getColumns().add(tcBrojKarte);
        super.getColumns().add(tcDestinacija);
        super.getColumns().add(tcVlasnik);

    }

}

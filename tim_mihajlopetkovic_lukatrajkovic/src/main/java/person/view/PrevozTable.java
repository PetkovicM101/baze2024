package person.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import person.model.Prevoz;
import person.model.Stanovi;

import javax.swing.*;
import java.sql.Timestamp;
import java.util.List;

public class PrevozTable extends TableView<Prevoz>{
    public PrevozTable(List<Prevoz> prevozi) {
        super(FXCollections.observableArrayList(prevozi));

        TableColumn<Prevoz, Integer> tcPrevozId = new TableColumn<>("Prevoz ID");
        TableColumn<Prevoz, Integer> tcBrojPrevoza = new TableColumn<>("Broj Prevoza");
        TableColumn<Prevoz, String> tcVrstPrevoza = new TableColumn<>("VrstaPrevoza");
        TableColumn<Prevoz , Integer> tcPlaneta = new TableColumn<>("Planeta");
        TableColumn<Prevoz, Timestamp> tcDatum = new TableColumn<>("Datum i vreme polaska");


        tcPrevozId.setCellValueFactory(new PropertyValueFactory<>("prevozId"));
        tcBrojPrevoza.setCellValueFactory(new PropertyValueFactory<>("brojPrevoza"));
        tcVrstPrevoza.setCellValueFactory(new PropertyValueFactory<>("vrstaPrevoza"));
        tcPlaneta.setCellValueFactory(new PropertyValueFactory<>("planeta"));
        tcDatum.setCellValueFactory(new PropertyValueFactory<>("datumVremePolaska"));


        super.getColumns().add(tcPrevozId);
        super.getColumns().add(tcBrojPrevoza);
        super.getColumns().add(tcVrstPrevoza);
        super.getColumns().add(tcPlaneta);
        super.getColumns().add(tcDatum);

    }
}

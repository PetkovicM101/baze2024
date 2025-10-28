package person.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import person.model.KupljenStan;

import java.util.List;

public class KupljenStanTable extends TableView<KupljenStan> {
    public KupljenStanTable(List<KupljenStan> kupljenStan) {
        super(FXCollections.observableArrayList(kupljenStan));

        TableColumn<KupljenStan, Integer> tcKupljenId = new TableColumn<>("ID");
        TableColumn<KupljenStan, String> tcNazivObjekta = new TableColumn<>("Naziv Objekta");
        TableColumn<KupljenStan, Integer> tcKvadratura = new TableColumn<>("Kvadratura");

        tcKupljenId.setCellValueFactory(new PropertyValueFactory<>("kupljenStanId"));
        tcNazivObjekta.setCellValueFactory(new PropertyValueFactory<>("nazivObjekta"));
        tcKvadratura.setCellValueFactory(new PropertyValueFactory<>("kvadratura"));


        super.getColumns().add(tcKupljenId);
        super.getColumns().add(tcNazivObjekta);
        super.getColumns().add(tcKvadratura);

    }
}

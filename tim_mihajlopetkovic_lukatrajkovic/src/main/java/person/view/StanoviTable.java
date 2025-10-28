package person.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import person.model.Planeta;
import person.model.Stanovi;

import java.util.List;

public class StanoviTable extends TableView<Stanovi> {
    public StanoviTable(List<Stanovi> stanovi) {
        super(FXCollections.observableArrayList(stanovi));

        TableColumn<Stanovi, Integer> tcStanovId = new TableColumn<>("Stan ID");
        TableColumn<Stanovi, Integer> tcKvadratura = new TableColumn<>("Kvadratura");
        TableColumn<Stanovi, String> tcNaziv = new TableColumn<>("Naziv");
        TableColumn<Stanovi , Integer> tcBrojStanova = new TableColumn<>("Broj stanova");
        TableColumn<Stanovi, Integer> tcPlaneta = new TableColumn<>("Planeta");


        tcStanovId.setCellValueFactory(new PropertyValueFactory<>("stanoviId"));
        tcKvadratura.setCellValueFactory(new PropertyValueFactory<>("kvadratura"));
        tcNaziv.setCellValueFactory(new PropertyValueFactory<>("nazivStana"));
        tcBrojStanova.setCellValueFactory(new PropertyValueFactory<>("brojStanova"));
        tcPlaneta.setCellValueFactory(new PropertyValueFactory<>("planeta"));


        super.getColumns().add(tcStanovId);
        super.getColumns().add(tcKvadratura);
        super.getColumns().add(tcNaziv);
        super.getColumns().add(tcBrojStanova);
        super.getColumns().add(tcPlaneta);

    }
}

package person.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import person.model.Planeta;

import java.time.LocalDate;
import java.util.List;

public class PlanetaTable extends TableView<Planeta> {
    public PlanetaTable(List<Planeta> values) {
        super(FXCollections.observableArrayList(values));

        TableColumn<Planeta, Integer> tcPlanetaId = new TableColumn<>("Planeta ID");
        TableColumn<Planeta, Integer> tcUdaljenostOdZvezda = new TableColumn<>("Udaljenost od Zvezda");
        TableColumn<Planeta, Integer> tcNajnizaTemperatura = new TableColumn<>("Najniza Temperatura");
        TableColumn<Planeta, Integer> tcNajvisaTemperatura = new TableColumn<>("Najvisa Temperatura");
        TableColumn<Planeta, Integer> tcKiseonik = new TableColumn<>("Kiseonik");
        TableColumn<Planeta, Integer> tcMaksimalnaVisinaAtmosfere = new TableColumn<>("Maksimalna Visina Atmosfere");
        TableColumn<Planeta, Integer> tcBrojPreminulih = new TableColumn<>("Broj Preminulih");
        TableColumn<Planeta, String> tcNaziv = new TableColumn<>("Naziv");
        TableColumn<Planeta, Integer> tcGas = new TableColumn<>("Gas");

        tcPlanetaId.setCellValueFactory(new PropertyValueFactory<>("planetaId"));
        tcUdaljenostOdZvezda.setCellValueFactory(new PropertyValueFactory<>("udaljenostOdZvezda"));
        tcNajnizaTemperatura.setCellValueFactory(new PropertyValueFactory<>("najnizaTemperatura"));
        tcNajvisaTemperatura.setCellValueFactory(new PropertyValueFactory<>("najvisaTemperatura"));
        tcKiseonik.setCellValueFactory(new PropertyValueFactory<>("kiseonik"));
        tcMaksimalnaVisinaAtmosfere.setCellValueFactory(new PropertyValueFactory<>("maksimalnaVisinaAtmosfere"));
        tcBrojPreminulih.setCellValueFactory(new PropertyValueFactory<>("brojPreminulih"));
        tcNaziv.setCellValueFactory(new PropertyValueFactory<>("naziv"));
        tcGas.setCellValueFactory(new PropertyValueFactory<>("gas"));

        super.getColumns().add(tcPlanetaId);
        super.getColumns().add(tcUdaljenostOdZvezda);
        super.getColumns().add(tcNajnizaTemperatura);
        super.getColumns().add(tcNajvisaTemperatura);
        super.getColumns().add(tcKiseonik);
        super.getColumns().add(tcMaksimalnaVisinaAtmosfere);
        super.getColumns().add(tcBrojPreminulih);
        super.getColumns().add(tcNaziv);
        super.getColumns().add(tcGas);
    }
}

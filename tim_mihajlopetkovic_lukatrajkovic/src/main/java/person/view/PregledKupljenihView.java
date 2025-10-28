package person.view;

import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import person.controller.KupiStanController;
import person.model.KupljenStan;
import person.model.KupljenaKarta;
import person.model.Prevoz;
import person.model.Stanovi;
import person.model.base.Server;
import person.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.List;

public class PregledKupljenihView extends Stage {
    private TableView<KupljenStan> kupljeniStanovi;
    private TableView<KupljenaKarta> kartaTableView;
    private HBox hBox;

    public PregledKupljenihView(Integer korisnik_id) {
        kupljeniStanovi = new KupljenStanTable(JDBCUtils.selectAllFromKupljeniStanovi(korisnik_id));
        kartaTableView = new KupljenaKartaTable(JDBCUtils.selectAllFromKupljenaKarta(korisnik_id));

        hBox = new HBox();
        hBox.getChildren().addAll(kupljeniStanovi,kartaTableView);
        hBox.setSpacing(10);
        hBox.setAlignment(Pos.CENTER);
        Scene scene = new Scene(hBox);
        setScene(scene);
    }

    public TableView<KupljenStan> getKupljeniStanovi() {
        return kupljeniStanovi;
    }

    public void setKupljeniStanovi(TableView<KupljenStan> kupljeniStanovi) {
        this.kupljeniStanovi = kupljeniStanovi;
    }

    public void sethBox(HBox hBox) {
        this.hBox = hBox;
    }

    public TableView<KupljenaKarta> getKartaTableView() {
        return kartaTableView;
    }

    public void setKartaTableView(TableView<KupljenaKarta> kartaTableView) {
        this.kartaTableView = kartaTableView;
    }
}


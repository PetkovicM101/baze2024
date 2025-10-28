package person.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import person.controller.NazadController;
import person.controller.OdaberiPrevozController;
import person.controller.OdaberiStanController;
import person.model.Planeta;
import person.model.base.Server;
import person.model.utility.JDBCUtils;

public class OdabirPlanetaView extends Stage{
    private TableView<Planeta> planetaTable ;
    private Button btnOdaberiStan;
    private Button btnOdaberiPrevoz;
    private Button btnNazad;
    private VBox vBox;
    private GridPane gridPane;
    private HBox hBox;
    private int korisnik_id;


    public OdabirPlanetaView(int id_korisnik) {
        korisnik_id = id_korisnik;
        planetaTable = new PlanetaTable(Server.SERVER.getPlanete());
        btnOdaberiStan = new Button("OdaberiStan");
        btnNazad = new Button("Nazad");
        btnOdaberiPrevoz = new Button("OdaberiPrevoz");
        //btnOdaberiStan.setDisable(true);
        //btnOdaberiPrevoz.setDisable(true);
        gridPane = new GridPane();

        btnOdaberiStan.setOnAction(new OdaberiStanController(this));
        btnNazad.setOnAction(new NazadController(this));
        btnOdaberiPrevoz.setOnAction(new OdaberiPrevozController(this));

        gridPane.addRow(0,planetaTable);
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        hBox = new HBox();
        hBox.getChildren().addAll(btnOdaberiStan,btnOdaberiPrevoz, btnNazad);
        hBox.setAlignment(Pos.CENTER);

        vBox = new VBox();
        vBox.getChildren().addAll(gridPane,hBox);
        vBox.setAlignment(Pos.CENTER);
        Scene scene = new Scene(vBox);
        vBox.setSpacing(10);
        setScene(scene);

        this.setTitle("Odabir Planeta");
        this.setHeight(500);
        this.setWidth(750);
    }

    public TableView<Planeta> getPlanetaTable() {
        return planetaTable;
    }

    public void setPlanetaTable(TableView<Planeta> planetaTable) {
        this.planetaTable = planetaTable;
    }

    public Integer getKorisnik_id() {
        return korisnik_id;
    }

    public void setKorisnik_id(Integer korisnik_id) {
        this.korisnik_id = korisnik_id;
    }
}

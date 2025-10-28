package person.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import person.controller.AddControl;
import person.controller.FilterControl;
import person.controller.OdaberiPlanetuAction;
import person.controller.PregledKuljenihController;
import person.model.Person;
import person.model.base.Server;

import java.time.LocalDate;
import java.util.ArrayList;

public class MainView extends Stage {

    private final BorderPane root = new BorderPane();
    private Integer Id_korisnik;

    private final Button btnOdaberiPlanetu = new Button("Odaberi planetu");
    private final Button btnPrikazKlupljenih = new Button("Prikaz klupljenih");
    public MainView() {
        super.setTitle("Person JDBC");



        this.btnOdaberiPlanetu.setOnAction(new OdaberiPlanetuAction(this));
        this.btnPrikazKlupljenih.setOnAction(new PregledKuljenihController(this));
        System.out.println("ID:"+Id_korisnik+"\n");
        this.root.setCenter(addBox());
        super.setScene(new Scene(this.root));
        this.setHeight(250);
        this.setWidth(250);
    }

    private GridPane addBox() {
        GridPane gridPane = new GridPane();
        gridPane.add(this.btnOdaberiPlanetu, 1, 4);
        gridPane.add(this.btnPrikazKlupljenih, 1, 5);
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(10));
        gridPane.setAlignment(Pos.CENTER);
        return gridPane;
    }

    public int getId_korisnik() {
        return Id_korisnik;
    }

    public void setId_korisnik(int id_korisnik) {
        Id_korisnik = id_korisnik;
    }
}

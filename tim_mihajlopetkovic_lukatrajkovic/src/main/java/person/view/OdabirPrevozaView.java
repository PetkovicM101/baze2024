package person.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import person.controller.KupiKartuController;
import person.model.Prevoz;
import person.model.base.Server;
import person.model.utility.JDBCUtils;

public class OdabirPrevozaView extends Stage{
    private TableView<Prevoz> prevozTableView;
    private Button btnOdaberi;
    private GridPane gridPane;
    private Label lblPlaneta;
    private VBox vBox;
    private int id_korisnik;
    public OdabirPrevozaView(int id,int korisnik_id) {
        id_korisnik = korisnik_id;
        btnOdaberi = new Button("Odaberi");
        lblPlaneta = new Label("");
        prevozTableView = new PrevozTable(JDBCUtils.getAllPrevozi(id));
        btnOdaberi.setOnAction(new KupiKartuController(this));
        vBox = new VBox();
        vBox.getChildren().addAll(lblPlaneta, btnOdaberi);
        gridPane = new GridPane();
        gridPane.addRow(0, prevozTableView, vBox);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        Scene scene = new Scene(gridPane);
        setScene(scene);
    }

    public TableView<Prevoz> getPrevozTableView() {
        return prevozTableView;
    }

    public void setPrevozTableView(TableView<Prevoz> prevozTableView) {
        this.prevozTableView = prevozTableView;
    }

    public Label getLblPlaneta() {
        return lblPlaneta;
    }

    public void setLblPlaneta(Label lblPlaneta) {
        this.lblPlaneta = lblPlaneta;
    }

    public Button getBtnOdaberi() {
        return btnOdaberi;
    }

    public void setBtnOdaberi(Button btnOdaberi) {
        this.btnOdaberi = btnOdaberi;
    }

    public int getId_korisnik() {
        return id_korisnik;
    }

    public void setId_korisnik(int id_korisnik) {
        this.id_korisnik = id_korisnik;
    }
}

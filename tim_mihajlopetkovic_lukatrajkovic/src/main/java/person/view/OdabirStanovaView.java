package person.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import person.controller.KupiStanController;
import person.model.Stanovi;
import person.model.base.Server;
import person.model.utility.JDBCUtils;

public class OdabirStanovaView extends Stage {
    private TableView<Stanovi> stanoviTable;
    private Button btnOdaberi;

    private GridPane gridPane;
    private int id_korisnik;


    public OdabirStanovaView(int id,int korisnik_id) {
        id_korisnik = korisnik_id;
        stanoviTable = new StanoviTable(JDBCUtils.getAllStanovi(id));
        btnOdaberi = new Button("KupiStan");
        btnOdaberi.setOnAction(new KupiStanController(this));

        gridPane = new GridPane();
        gridPane.addRow(0, stanoviTable, btnOdaberi);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        Scene scene = new Scene(gridPane);
        setScene(scene);
    }

    public TableView<Stanovi> getStanoviTable() {
        return stanoviTable;
    }

    public void setStanoviTable(TableView<Stanovi> stanoviTable) {
        this.stanoviTable = stanoviTable;
    }

    public Integer getId_korisnik() {
        return id_korisnik;
    }

    public void setId_korisnik(Integer id_korisnik) {
        this.id_korisnik = id_korisnik;
    }
}

package person.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import person.controller.MainController;
import person.model.Person;

public class RegistrujView extends Stage {
    private VBox vBox;
    private GridPane gp;

    private Label imeLbl;
    private Label prezimeLbl;
    private Label korisnickoImeLbl;
    private Label lozinkaLbl;

    private TextField imeTextField;
    private TextField prezimeTextField;
    private TextField korisnickoTextField;
    private PasswordField lozinkaTextField;

    private Button registrujButton;
    public RegistrujView() {
        vBox = new VBox();
        gp = new GridPane();

        imeLbl = new Label("Ime: ");
        prezimeLbl = new Label("Prezime: ");
        korisnickoImeLbl = new Label("Korisnicko: ");
        lozinkaLbl = new Label("Lozinka: ");
        imeTextField = new TextField();
        prezimeTextField = new TextField();
        korisnickoTextField = new TextField();
        lozinkaTextField = new PasswordField();

        gp.addRow(0, imeLbl, imeTextField );
        gp.addRow(1, prezimeLbl, prezimeTextField );
        gp.addRow(2, korisnickoImeLbl, korisnickoTextField );
        gp.addRow(3, lozinkaLbl, lozinkaTextField );

        gp.setHgap(10);
        gp.setVgap(10);
        gp.setAlignment(Pos.CENTER);
        gp.setHgap(10);
        gp.setVgap(10);

        registrujButton = new Button("Registruj");
        registrujButton.setOnAction(new MainController(this));
        vBox.getChildren().add(gp);
        vBox.getChildren().add(registrujButton);
        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(10);


        Scene scene = new Scene(vBox);
        this.setHeight(300);
        this.setWidth(400);
        this.setScene(scene);
    }

    public TextField getImeTextField() {
        return imeTextField;
    }

    public void setImeTextField(TextField imeTextField) {
        this.imeTextField = imeTextField;
    }

    public TextField getPrezimeTextField() {
        return prezimeTextField;
    }

    public void setPrezimeTextField(TextField prezimeTextField) {
        this.prezimeTextField = prezimeTextField;
    }

    public TextField getKorisnickoTextField() {
        return korisnickoTextField;
    }

    public void setKorisnickoTextField(TextField korisnickoTextField) {
        this.korisnickoTextField = korisnickoTextField;
    }

    public PasswordField getLozinkaTextField() {
        return lozinkaTextField;
    }

    public void setLozinkaTextField(PasswordField lozinkaTextField) {
        this.lozinkaTextField = lozinkaTextField;
    }
}

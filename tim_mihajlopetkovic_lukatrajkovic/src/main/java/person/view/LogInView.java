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

public class LogInView extends Stage {
    private VBox vbox;
    private GridPane gp;

    private Label imeLbl;
    private Label lozinkaLbl;

    private TextField imeTxt;
    private PasswordField lozinkaTxt;

    private Button loginBtn;
    public LogInView() {
        vbox = new VBox();
        gp= new GridPane();
        imeLbl= new Label("Korisnicko: ");
        lozinkaLbl= new Label("Lozinka: ");
        imeTxt= new TextField();
        lozinkaTxt= new PasswordField();

        loginBtn= new Button("Login");
        loginBtn.setOnAction(new MainController(this));
        gp.addRow(0, imeLbl, imeTxt);
        gp.addRow(1, lozinkaLbl, lozinkaTxt);
        gp.setAlignment(Pos.CENTER);
        gp.setHgap(10);
        gp.setVgap(10);

        vbox.getChildren().add(gp);
        vbox.getChildren().add(loginBtn);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(10);

        Scene scene= new Scene(vbox);
        this.setScene(scene);
        this.setHeight(200);
        this.setWidth(300);
        this.setTitle("LogIn");

    }

    public TextField getImeTxt() {
        return imeTxt;
    }

    public void setImeTxt(TextField imeTxt) {
        this.imeTxt = imeTxt;
    }

    public PasswordField getLozinkaTxt() {
        return lozinkaTxt;
    }

    public void setLozinkaTxt(PasswordField lozinkaTxt) {
        this.lozinkaTxt = lozinkaTxt;
    }
}

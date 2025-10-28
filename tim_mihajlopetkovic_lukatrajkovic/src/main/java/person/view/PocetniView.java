package person.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import person.controller.LogInController;
import person.controller.RegistrujController;


public class PocetniView extends Stage {
    private HBox hBox;
    private Button LogIn;
    private Button Register;

    public PocetniView() {
        LogIn = new Button("LogIn");
        Register = new Button("Register");

        hBox = new HBox();
        hBox.getChildren().add(LogIn);
        LogIn.setOnAction(new LogInController(this));
        hBox.getChildren().add(Register);
        Register.setOnAction(new RegistrujController(this));
        hBox.setAlignment(Pos.CENTER);
        hBox.setSpacing(60);

        Scene scene = new Scene(hBox);
        this.setHeight(200);
        this.setWidth(300);
        this.setScene(scene);
        this.setTitle("Pocetni");

    }

}

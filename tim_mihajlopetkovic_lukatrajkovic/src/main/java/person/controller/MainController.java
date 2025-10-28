package person.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.stage.Stage;
import person.model.utility.JDBCUtils;
import person.view.LogInView;
import person.view.MainView;
import person.view.RegistrujView;

public class MainController implements EventHandler<ActionEvent> {
    private RegistrujView registrujView;
    private LogInView logInView;
    private Stage stage;

    public MainController(Stage stage) {
        this.stage = stage;
        if (stage instanceof RegistrujView){
            registrujView =  (RegistrujView) stage;
        } else if (stage instanceof LogInView){
            logInView =  (LogInView) stage;
        }
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        if (registrujView != null){
            JDBCUtils.RegistrujOsobu(registrujView.getImeTextField().getText(),registrujView.getPrezimeTextField().getText(), registrujView.getKorisnickoTextField().getText(), registrujView.getLozinkaTextField().getText());
        }
        Integer id = JDBCUtils.login(logInView.getImeTxt().getText(), logInView.getLozinkaTxt().getText());
        if (logInView != null){
            if (id == null){
                return;
            }

        }
        MainView mainView = new MainView();
        mainView.show();
        mainView.setId_korisnik(id);
        System.out.println("ID:"+id+"\n");
        stage.close();
    }
}

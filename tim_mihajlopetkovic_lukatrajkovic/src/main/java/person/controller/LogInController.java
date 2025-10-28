package person.controller;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import person.App;
import person.Main;
import person.view.LogInView;
import person.view.MainView;
import person.view.PocetniView;


public class LogInController implements EventHandler<ActionEvent> {
    private PocetniView pocetniView;

    public LogInController(PocetniView pocetniView) {
        this.pocetniView = pocetniView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        LogInView logInView = new LogInView();
        logInView.show();
        pocetniView.close();
    }
}

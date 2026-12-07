package Test;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CounterView extends Application {
    private int clicks = 0;
    @Override
    public void start(Stage stage) {
        Label label = new Label("0");
        Button button = new Button("+1");
        button.setOnAction(event -> {
            clicks++;
            label.setText("" + clicks);
        });
        VBox root = new VBox(label, button);
        stage.setScene(new Scene(root));
        stage.show();
    }
}

package Test;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloView extends Application {
    @Override
    public void start(Stage stage){
        Label label = new Label("Hello");
        Button buttom = new Button("Click");

        buttom.setOnAction(event -> label.setText("clicked!"));

        VBox root = new VBox(label, buttom);
        stage.setScene(new Scene(root, 300, 200));
        stage.show();
    }
}

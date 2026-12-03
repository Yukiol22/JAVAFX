package Task_6_3.view;

import Task_6_3.controller.PetController;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class PetView extends Application {
    private static final int WIDTH = 500;
    private static final int HEIGHT = 400;
    private static final int PET_SIZE = 40;

    private PetController controller;
    private GraphicsContext gc;
    private Image petImage;

    @Override
    public void init() {
        controller = new PetController(this);
    }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        gc = canvas.getGraphicsContext2D();
        petImage = new Image(getClass().getResourceAsStream("/pet.png"));

        canvas.setOnMouseMoved(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                controller.mouseMoved(event.getX(), event.getY());
            }
        });

        canvas.setOnMouseExited(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                controller.mouseExited();
            }
        });

        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setTitle("test");
        stage.show();

        controller.startLoop();
    }

    public void draw(double x, double y) {
        gc.clearRect(0, 0, WIDTH, HEIGHT);
        gc.drawImage(petImage, x - PET_SIZE / 2, y - PET_SIZE / 2, PET_SIZE, PET_SIZE);
    }
}
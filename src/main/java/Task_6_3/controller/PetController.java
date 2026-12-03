package Task_6_3.controller;

import Task_6_3.model.Pet;
import Task_6_3.view.PetView;
import javafx.application.Platform;

public class PetController {
    private Pet pet;
    private PetView view;

    public PetController(PetView view) {
        this.view = view;
        this.pet = new Pet(100, 100);
    }


    public void mouseMoved(double x, double y) {
        pet.setTarget(x,y);
    }


    public void mouseExited() {
       pet.stop();
    }


    public void startLoop() {
        Thread loop = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {

                    pet.step();

                    double x = pet.getX();
                    double y = pet.getY();
                    Platform.runLater(new Runnable() {
                        @Override
                        public void run() {
                            view.draw(x, y);
                        }
                    });

                    try {
                        Thread.sleep(20);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
            }
        });
        loop.setDaemon(true);
        loop.start();
    }
}
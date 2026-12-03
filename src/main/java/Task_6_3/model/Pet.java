package Task_6_3.model;

public class Pet {
    private double x;
    private double y;
    private double targetX;
    private double targetY;
    private boolean moving = false;
    private double speed = 2;

    public Pet(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setTarget(double targetX, double targetY) {
        this.targetX = targetX;
        this.targetY = targetY;
        moving = true;
    }

    public void stop() {
        moving = false;
    }

    public void step() {
        if (!moving) {
            return;
        }

        double dx = targetX - x;
        double dy = targetY - y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance <= speed) {
            x = targetX;
            y = targetY;
            moving = false;
        } else {
            x = x + dx / distance * speed;
            y = y + dy / distance * speed;
        }
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}



interface Motor {
    int capacity = 10;
    void run();
    void consume();
}

class WashingMachine implements Motor {
    public void run() {
        System.out.println("Motor is running");
    }

    public void consume() {
        System.out.println("Motor is consuming power");
    }
}

public class Main2 {
    public static void main(String[] args) {

        WashingMachine wm = new WashingMachine();
        wm.run();
        wm.consume();
        System.out.println("Capacity of the motor is " + Motor.capacity);
    }
}

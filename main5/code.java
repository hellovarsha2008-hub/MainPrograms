import java.util.Scanner;

class Car {
    String model;
    String color;

    void start() {
        System.out.println(model + " (" + color + ") has started.");
    }

    void stop() {
        System.out.println(model + " (" + color + ") has stopped.");
    }
}

public class main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Model = ");
        String model = sc.nextLine();

        System.out.print("Color = ");
        String color = sc.nextLine();

        Car c = new Car();

        c.model = model;
        c.color = color;

        System.out.print("Enter operation (start/stop/startstop/startstart/startstopstart): ");
        String operation = sc.nextLine();

        if (operation.equals("start")) {
            c.start();
        }
        else if (operation.equals("stop")) {
            c.stop();
        }
        else if (operation.equals("startstop")) {
            c.start();
            c.stop();
        }
        else if (operation.equals("startstart")) {
            c.start();
            c.start();
        }
        else if (operation.equals("startstopstart")) {
            c.start();
            c.stop();
            c.start();
        }

        System.out.println("==========================");
        System.out.println("NAME:VARSHA.S.S");
        System.out.println("REG.NO:2117250020494");
        System.out.println("==========================");
    }
}

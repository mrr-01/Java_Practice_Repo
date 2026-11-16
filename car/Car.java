public class Car{
    String make = "Audi";
    String model = "R8 Quttro";
    int year = 2010;
    double price = 12000.00;
    boolean isRunning = false;

    void start(){
        System.out.println("You start the Engine.");
    }

    void stop(){
        System.out.println("You stop the car.");
    }
    void drive(){
        System.out.println("You drive the " + model);
    }
    void brake(){
        System.out.println("You brake the "+ model);
    }
}

public class Main{
    public static void main(String[] args){

        Car car = new Car();
        Car car1 = new Car();

        System.out.println(car.make + " " + car.model);
        System.out.println(car1.make + " " + car.model);

        car.stop();
    }
}

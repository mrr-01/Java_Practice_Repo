import java.util.*;
public class Lecture2{
    public static void main(String[] args){
    int numPacket;
    double discountRate;
    double pricePerPacket = 100;
    int order;

    int option;


    do{
        Scanner scanner = new Scanner(System.in);
        System.out.println("Pick and option: ");
        System.out.println("1.) Individual.");
        System.out.println("2.) Retailer.");
        System.out.println("3.) Exit. ");
        option = scanner.nextInt();

        if (option == 1){
            System.out.println("Enter the order amount: ");
            order = scanner.nextInt();
           //For Individual
           if (order >= 12){
               discountRate = 0.15;
           }else{
               discountRate = 0.0;
           }
           double actualPrice = order * pricePerPacket;
           double discount = actualPrice * discountRate;
           double newPrice = actualPrice - discount;
           System.out.println("Discount of "+ discountRate+ " applied. "+ "You are to pay " + newPrice);
           break;

        }
        //For Retailer

        else if (option == 2){
            System.out.println("Enter the order amount: ");
            order = scanner.nextInt();
            if (order > 85){
                discountRate = 0.50;
            }else if (order > 47 && order < 85){
                discountRate = 0.40;
            }else if (order > 12 && order < 49){
                discountRate = 0.30;
            }else{
                discountRate = 0.15;
            }
            double actualPrice = order * pricePerPacket;
            double discount = actualPrice * discountRate;
            double newPrice = actualPrice - discount;
            System.out.println("Discount of "+ discountRate+ " applied. "+ "You are to pay " + newPrice);
            break;
        }else if (option == 3){
            System.out.println("Exiting!!!");
        }else{
            System.out.println("Invalid Option.");
        }

    }while(option != 3);
    }
}

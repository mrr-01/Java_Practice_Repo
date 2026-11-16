import java.util.Scanner;

public class PaymentTerminal {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int order;
        double discountRate;
        double actualPrice = 100;
        double price;
        int option;
        double discountPrice;


        do{
            System.out.println("PAYMENT TERMINAL");
            System.out.println("Pick an Option.");
            System.out.println("1. INDIVIDUAL");
            System.out.println("2. RETAILER");
            System.out.println("3. EXIT");
            System.out.println("Select an option: ");

            option  = scanner.nextInt();

            if (option == 1){
                //Individual
                System.out.print("Enter order quantity (packets): ");

                order = scanner.nextInt();

                if (order >= 12){
                    discountRate = 0.30;
                }
                else{
                    discountRate = 0;
                }

            discountPrice = actualPrice * discountRate;
            price = actualPrice - discountPrice;

            System.out.println("Discount Rate: " + (discountRate * 100) + "%");
            System.out.println("Discount Amount: $" + discountPrice);
            System.out.println("Total Cost: $" + price);

            //RETAILER
            } else if (option == 2){
                System.out.print("Enter order quantity (packets): ");
                order = scanner.nextInt();

                if (order < 13){
                    discountRate = 0.15;
                    }
                else if (order <=48){
                    discountRate = 0.30;
                    }
                else if (order <=84){
                    discountRate = 0.48;
                    }
                else {
                    discountRate = 0.5;
                     }

                discountPrice = actualPrice * discountRate;
                price = actualPrice - discountPrice;

                System.out.println("Discount Rate: " + (discountRate * 100) + "%");
                System.out.println("Discount Amount: $" + discountPrice);
                System.out.println("Total Cost: $" + price);


        } else if (option == 3){
            System.out.println("Good Bye!");
        } else{
            System.out.println("INvalid Option.");
        }

        }while (option != 3);
    }
}

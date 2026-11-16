import java.util.Scanner;
public class PinVerify{
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        int pin = 6024;
        int inputPin;
        int i = 3;
        do{
             System.out.println("Enter you pin");
             inputPin = scanner.nextInt();
             if(inputPin == pin){
                 System.out.print("Access Granted.");
                 break;
             }else{
                 System.out.println("You have " + (i - 1) +" tries remaining.");
                 i = i-1;
                 }
            if(i == 0){
                System.out.println("Card Blocked.");
            }else{
                continue;
            }
        }
        while(i != 0);
    }
}

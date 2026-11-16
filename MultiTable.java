//input a number
// for loop
import java.util.Scanner;

public class MultiTable{
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        int num;
        System.out.println("Enter a number: ");
        num = scanner.nextInt();
        int out;
        int[][] table = new int[13][13];

        for (int j = 0; j<13; j++){
        for(int i = 0; i<13; i++){
            table[i][j] = i * j;
            }
        }
    for(int i = 0; i < 13; i ++){
        for(int j =0; j<13; j++){
            System.out.printf("%4d", table[i][j]);
        }
        System.out.println();
    }
    }
}

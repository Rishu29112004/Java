//Sum by using user input...
import java.util.Scanner;

public class Day2 {
    public static void main (String[] args){
        System.out.println("Sum of 2 numbers:");
        Scanner first= new Scanner(System.in);
        System.out.println("Enter first number:");
        int a=first.nextInt();
         Scanner second= new Scanner(System.in);
        System.out.println("Enter second number:");
        int b=second.nextInt();
        int sum=a+b;
        System.out.println("sum of two numbers "+ sum);
    }
}

// 1. Swap Two Numbers
import java.util.Scanner;
public class Day4 {
    public static void main (String args[]){

        Scanner sc= new Scanner (System.in);

        System.out.println("Enter first value:");
        int a=sc.nextInt();
        System.out.println("Enter second value:");
        int b=sc.nextInt();

        int temp=a;
        a=b;
        b=temp;

        System.out.println("a="+a);
        System.out.println("b="+b);

    }
}

// 1. Swap Two Numbers
import java.util.Scanner;
// public class Day4 {
//     public static void main (String args[]){

//         Scanner sc= new Scanner (System.in);

//         System.out.println("Enter first value:");
//         int a=sc.nextInt();
//         System.out.println("Enter second value:");
//         int b=sc.nextInt();

//         int temp=a;
//         a=b;
//         b=temp;

//         System.out.println("a="+a);
//         System.out.println("b="+b);

//     }
// }


// 2. Leap Year Check
// public class Day4{
//     public static void main (String srt[]){
//         Scanner year=new Scanner(System.in);

//         System.out.println("Enter year:");
//         int num=year.nextInt();
       
//         if(num % 400 == 0 || (num % 4==0 && num % 100 !=0)){
//             System.out.println("Leap Year");
//         }
//         else{
//             System.out.println("Not a leap year");
//         }
//     }
// }



// 3. 3. Sum of Digits

public class Day4{
    public static void main (String are[]){
         int[] a = {1, 2, 3, 4, 5};
        int sum=0;
        for(int i=0; i<=a.length-1; i++){
              sum+=a[i];
              
        }
        System.out.println("Sum of num:"+sum);
    }
}
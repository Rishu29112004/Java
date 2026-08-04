//Simple if statement- it is use when we want to test a single constion.

// import java.util.Scanner;
// public class DecisionStatement {
//     public static void main (String []args){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter your age:");
//         int age=sc.nextInt();

//         if (age>=18){
//             System.out.println("Eligible for vote");
//         }
//     }
// }


// if-else Statement; it is decision making statement which has 2 statemet. if for true and else for false statement for single condition.


// import java.util.Scanner;
// public class DecisionStatement {
//     public static void main (String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter you age: ");
//         int age=sc.nextInt();
//         if(age>=18){
//             System.out.println("Your are eligible for vote.");
//         }else{
//             System.out.println("Your are not eligible for vote.");
//         }
//     }
// }
    


// else if ladder statements are the statement where we have multiple else if statement.

// import java.util.Scanner;
// public class DecisionStatement{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter your marks: ");
//         int marks=sc.nextInt();

//         if(marks>=90){
//             System.out.println("You got grade A");
//         }
//         else if (marks>=70){
//         System.out.println("You got grade B");
//         }
//         else if (marks>=50){
//             System.out.println("You got grade C");
//         }
//       else{
//         System.out.println("Fucked Up!");
//         }
// }
// }
    


// Nested if else statement - in this statement if else statement contain one more if else statement inside it.

// import java.util.Scanner;
// public class DecisionStatement{
//     public static void main (String []args){
//         System.out.print("Enter your age:");
//           Scanner sc=new Scanner(System.in);
//           int age=sc.nextInt();

//           if(age>=18){
//             System.out.println("Your are 18+");
//             System.out.print("You want driving licence? Y/N ");
//             Scanner ans=new Scanner(System.in);
//             String res=ans.next();
//              if(res.equalsIgnoreCase("Y")){
//                 System.out.println("Approved");
//              }
//              else{
//                 System.out.println("Not Approved");
//              }
//           }
//           else{
//                 System.out.print("Fucked up!");
//           }
//     }
// }




// Switch Statement- it is a multiple choice decision making statement where we want to choose one case statement out of multiple statements.

import java.util.Scanner;
public class DecisionStatement{
    public static void main (String args[]){
        int a=10,b=20;

        System.out.print("Enter you choice: 1.Add 2.Sub 3.Mul: ");
        Scanner sc=new Scanner(System.in);
        int choice=sc.nextInt();

        switch(choice){
            case 1:System.out.println("Add = "+(a+b));
            break;
                 case 2:System.out.println("Sub = "+(a-b));
            break;
                 case 3:System.out.println("Mul = "+(a*b));
            break;
            default:System.out.println("Wrong choise");

        }
        
}
}
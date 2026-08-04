// Whenever we have to repeat certain statement several times is called loop.



// While loop is a pre-test loop, it is used when we dont knoe the number of iteration in advance.
// it is also called the entry control loop.

// public class Looping {
//     public static void main (String []args){
//         int num=1;
//         while(num<=5){
//             System.out.println("Rishu");
//             num++;
//         }
//     }
// }


// do-while loop is a post-test loop, it is used when we want to execute loop body at leat one time even the condion is wrong.
// It is also called exit control loop.

// public class Looping{
//     public static void main (String args[]){
//         int num=-3;
//         do{
//             System.out.println("Rishu Hehe");
//             ++num;
//         }while(num<=5);
//     }
// }





// for loop is a most common loop that we use , and it is use when we want to perform initilazation, condition, and ince/decr in one line

// public class Looping {
//     public static void main (String args[]){
//         int a=1;
//         for(int i=a; i<=10; i++){
//             System.out.println("Rishu:"+a);
//             ++a;
//         }
//     }
// }


// for -each loop mainly use to perform loop in array elements

// public class Looping {
//      public static void main (String args[]){
//         int arr[]={1,2,3,4,5};
        
//         for(int a: arr){
//              System.out.println("Hehe"+a);
//              a++;
//         }
//      }   
// }


// nessted for loop is a loop which contain another loop insite it.

public class Looping{
    public static void main (String []args){
        int a,b;
        for(a=1; a<=5; a++){
            for(b=1; b<=5; b++){
                System.out.print("*");
            }
            System.out.println("*");

        }
    }
}


// Java is a high-level, object-oriented, platform-independent
// programming language developed by James Gosling at Sun Microsystems in 1995.

// Key Features of Java
// Object-Oriented – Uses classes and objects.
// Platform Independent – "Write Once, Run Anywhere" (WORA).
// Simple – Easy to learn and use.
// Secure – Provides security features like bytecode verification.
// Robust – Strong memory management and exception handling.
// Multithreaded – Can execute multiple tasks simultaneously.

public class Day1 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}


// We write classes in parcal naming convention.
// We write function and variable in camen naming convention.

///////////////////////////////////////////////////////////////////////////////////

// Chapter-1
// A variable is a container that stores data values in memory,
//  The value of a variable can change during program execution.
// int number=8

 
// Data Type
// A data type specifies the type of data that a variable can store.
// int=1,2,3,4,5


// 1.Primitive Data Type
// Primitive data types are the basic data types in JavaScript that
//  store a single value directly. They are immutable, meaning their
// values cannot be changed after creation.


// | Data Type | Size    | Example                |
// | --------- | ------- | ---------------------- |
// | byte      | 1 byte  | `byte a = 100;`        |
// | short     | 2 bytes | `short b = 2000;`      |
// | int       | 4 bytes | `int age = 21;`        |
// | long      | 8 bytes | `long num = 123456L;`  |
// | float     | 4 bytes | `float price = 99.9f;` |
// | double    | 8 bytes | `double cgpa = 8.75;`  |
// | char      | 2 bytes | `char grade = 'A';`    |
// | boolean   | 1 bit   | `boolean pass = true;` |


// 2.Non-Primitive Data Type
// Non-primitive data types are reference data types that can store multiple
//values and more complex data. They are mutable, meaning their contents can be changed after creation.

// it contains-
// String
// Arrays
// Classes
// Objects
// Interfaces



//////////////////////////////////////////////////////////////////////////


// Q.Write a java program to add three number.

 class Add3numbers {
  public static void main (String[] args){
    int a= 10;
    int b=20;
    int c=30;
    int sum=a+b+c;
    System.out.println(sum);
   }
}
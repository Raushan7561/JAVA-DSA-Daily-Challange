import java.util.*;
public class fun{

    public static void printHelloWorld () {
        System.out.println("Hello world");
        System.out.println("Hello world");
        System.out.println("Hello world");
        System.out.println("Hello world");
    }

    public static void calculateSum(int num1 , int num2) { //parameter and formal parameters used in functions deffinations
        
        int sum = num1 + num2;
        System.out.println("sum is: " + sum);
    }
    public static void main(String args[]) {
        //printHelloWorld();
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();

        System.out.println("Enter the second number: ");
        int b =  sc.nextInt();
                                                            //Actual parametrs  / argunment use when we want to call the function 
        calculateSum(a , b);
    }
}
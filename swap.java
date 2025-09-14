// swapping the number using call by value
//passing the copy value of original value is the concept of call by value
import java.util.*;

public class swap {
    public static void swapNumber(int a ,int b) {
        
        int temp = a;
        a = b;
        b = temp;

        System.out.println("a  = "+ a);
        System.out.println("b = "+ b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("Enter second number: ");
        int b = sc.nextInt();

        swapNumber(a , b);
    }

}

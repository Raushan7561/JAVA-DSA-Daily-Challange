//error is very common for beginners. Just remember: ✔️ void → Print inside method
//✔️ int → Return value, then print in main()

import java.util.*;

public class multiply {

    public static void multi (int a ,   int b) { //  yaha void ke jgh pe int print ho to reson upr haii
        int product  = a * b;
        //return product;
        System.out.println("a * b = "+ product);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter first number: ");
        int a = sc.nextInt();

        System.out.println("Enter second Number: ");
        int b = sc.nextInt();

        multi(a , b);
        // int prod =   multi(a , b);
        // System.out.println(" a * b = " + prod);
    }
}

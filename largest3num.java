import java.util.*;

public class largest3num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number:");
        int A = sc.nextInt();
        System.out.println("Enter the second number:");
        int B = sc.nextInt();
        System.out.println("Enter the third number:");
        int C = sc.nextInt();

        if( (A >= B) && (A >= C)){
            System.out.println("A is laargest number.");
        }
        else if ( B >= C){
            System.out.println("B is largest number.");
        }
        else{
            System.out.println("C is largest number");
        }
    }
}

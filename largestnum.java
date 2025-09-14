import java.util.*;

public class largestnum {
    public static void main(String avgs[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("First number is:");
        int num1 = sc.nextInt();

        System.out.println("Second number is:");
        int num2 = sc.nextInt();

        if( num1 > num2 ){
            System.out.println("Largest number is num1.");
        }
        else{
            System.out.println("Largest number is num2.");
        }
    }
}

import java.util.*;

public class armstrong {
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        int rem, result = 0;
        int c = n;
        while( n > 0){
            rem = n%10;
            n = n/10;
            result += rem * rem * rem;
        }
        if ( c == result){
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("Not a Armstrong Number");
        }
    } 
}

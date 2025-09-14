import java.util.*;
public class bincoff {

    public static int factorial(int n){
        int f= 1;
        for(int i = 1; i<=n; i++){
            f= f * i;
        }
        return f;
    }

    public static int binCoffe(int n, int r) {
        Scanner sc = new Scanner (System.in);
        System.out.println("The value of n:");
        n = sc.nextInt();
        int fact_n = factorial(n);

        System.out.println("The value of r:");
        r = sc.nextInt();
        int fact_r = factorial(r);
        
        int fact_nmr = factorial(n-r);
         
        int binCoffe = fact_n/(fact_r * fact_nmr);
        return binCoffe;
    }

    public static void main(String[] args) {
        //System.out.println("Factorial is : " + factorial(5));
        System.out.println( binCoffe(5,5));

    }
}

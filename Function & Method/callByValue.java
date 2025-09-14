import java.util.Scanner;

public class callByValue {
    //Swapping of a number
    public static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;

        System.out.println("a= "+a);
        System.out.println("b= "+b);
    }

    //Product of a number
    public static int multiply(int a, int b){
        int product= a*b;
        return product;
    }

    //factorial
    public static int factorial(int n){
        int f =1;
        for(int i =1; i<=n; i++){
            f =f*i;
        }
        return  f;
    }

    //binomial cofficent
    public static int bioCoff(int n, int r){
        int fact_n= factorial(n);
        int fact_r=factorial(r);
        int fact_nmr=factorial(n-r);

        int bioCoff=fact_n/(fact_r*fact_nmr);
        return bioCoff;
    }
    public static void main(String[] args) {
        // int a =2;
        // int b= 4;
        //  //swap(a, b);
        // int prod = multiply( a, b);
        // System.out.println("a*b = " +prod);

        //System.out.print(factorial(4));
        System.out.print(bioCoff(5, 4));
    }
}
import java.util.*;

public class calculator {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First Number:");
        int A = sc.nextInt();

        System.out.print("Enter second Number:");
        int B = sc.nextInt();

        System.out.print("Enter the operator:");
        char operator = sc.next().charAt(0);

        switch(operator){
            case '+' : 
                System.out.println(A+B);
                    break;
            case '-' : 
                System.out.println(A-B);
                    break;
            case '*' : 
                System.out.println(A*B);
                        break;
            case '/' : 
                System.out.println(A/B);
                    break;
            case '%' : 
                System.out.println(A%B);           
        }
    }    
}

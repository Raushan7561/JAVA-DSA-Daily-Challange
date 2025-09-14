import java.util.*;

public class break1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        do { 
            System.out.print("Enter the number: ");
            int n = sc.nextInt();
            if( n%10 == 0){
                break;
            }
            System.out.println("The number is: " +n);
        } while (true);
    }
}

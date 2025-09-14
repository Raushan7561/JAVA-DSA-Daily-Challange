import java.util.*;

public class dowhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of i: ");
        int i = sc.nextInt();

        do { 
            System.out.println("Hello World");
            i++;
        } while (i <=10);
    }
}

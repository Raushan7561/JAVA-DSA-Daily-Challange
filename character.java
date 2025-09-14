import java.util.*;

public class character{
    public static void main(String[] args) {
        Scanner sc = new Scanner  (System.in);
        System.out.println("Enter the number of lines:  ");
        int n = sc.nextInt();
        
        // System.out.println("Enter the character:");
        // char alpha = sc.nextChar();
        char ch = 'A';

        for(int i = 1; i <= n; i++){
            for(int chars =1; chars <=  i; chars++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
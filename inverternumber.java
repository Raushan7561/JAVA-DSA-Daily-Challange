import java.util.*;

public class inverternumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner  (System.in);
        System.out.println("Enter the number of lines:  ");
        int n = sc.nextInt();
        

        for(int i = 1; i <= n; i++){
            for(int number =1; number <= (n - i + 1); number++){
                System.out.print(number);
                //number++;
            }
            System.out.println();
        }
    }
}
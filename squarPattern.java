
import java.util.*;

public class squarPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int n = sc.nextInt();

        for(int line = 0;line <= n ; line++){
            for(int star = 1; star <= n; star++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}

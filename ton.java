import java.util.*;

public class ton {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the value of n:");
        int range = sc.nextInt();
        int i = 1;
        while(i <= range ){
            System.out.print(i + " ");
            i++;
        }
        System.out.println();
    }
}

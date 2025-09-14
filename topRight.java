import java.util.*;

public class topRight{
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();

        for(int line = 1; line <= n; line++){
            for(int star = 1; star <= n; star++){
                if(line - star <= 0){
                System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
     }
}

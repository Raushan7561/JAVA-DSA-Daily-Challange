import java.util.*;

public class bottonRight{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the numbr:");
        int n = sc. nextInt();

        for(int line = 1 ; line <= n; line++){
            for(int star = 1 ; star <= n ; star++){
                if(line + star >=  n + 1){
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
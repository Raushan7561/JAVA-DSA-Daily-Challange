import java.util.*;

public class reverse {
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number:");
        int number = sc.nextInt();

        while( number > 0){
            int lastdigit = number % 10;
            System.out.print(lastdigit);
            number = number / 10;
        }
        // for( number ; number > 0; number / 10 ){
        //     int lastdigit = number % 10;
        //     System.out.print(lastdigit);
        //     //number = number / 10;
        // }
        System.out.println();
    }
}

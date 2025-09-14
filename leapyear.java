import java.util.*;  // Sabhi utility classes import ki ja rahi hain

public class leapyear {  // Main class
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // User input ke liye Scanner object create kiya
        
        System.out.print("Input the year: ");  // User se ek year input lene ke liye message print kiya
        int year = sc.nextInt();  // User se ek integer value input liya (year)

        // if(year%4 != 0){
        //     System.out.println(" Not a leap year");
        // }
        // else{
        //     if(year%100 != 0){
        //         System.out.println("is a leap year");
        //     }
        //     else{
        //         if(year%400 != 0){
        //             System.out.println("Not a leap year");
        //         }
        //         else{
        //             System.out.println("Is a leap year");
        //         }
        //     }
        // }

        if(year%4 !=0){
            System.out.println("Not a leap year");
        }
        else if ( year%4 == 0 && year%100 != 0){
            System.out.println("Is a leap year");
        }
        else if( year%4 == 0 && year%100 == 0 && year%400 !=0){
            System.out.println("Not a leap year");
        }
        else{
            System.out.println("Is a leap year");
        }
    }
}

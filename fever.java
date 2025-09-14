import java.util.*;

public class fever {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Enter the temperature:");
        double temp = sc.nextDouble();

        if(temp > 100){
            System.out.println("suffer from fever");
        }
        else{
            System.out.println("not suffer from fever");
        }
    }
}

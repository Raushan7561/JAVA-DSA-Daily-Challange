import java.util.*;
// import javax.swing.plaf.synth.SynthRadioButtonMenuItemUI;

public class factorial1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int number;
        int fact = 1;

        System.out.println("The positive number is: ");
        number = sc.nextInt();

        for(int i=1; i<=number; i++){
            fact*=i;
        }
        System.out.println("the factorial is : " +fact);
    }
}

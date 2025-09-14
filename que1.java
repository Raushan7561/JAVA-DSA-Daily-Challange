
import java.util.Scanner;

public class que1
 {
    public static void main(String arg[])
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the firsst number: ");
        int num1 = scanner.nextInt();
        
        System.out.print("enteer seecondd no: ");
        int num2 = scanner.nextInt();

        System.out.print("enter third no: ");
        int num3 = scanner.nextInt();

        int average = (num1 +  num2 + num3) / 3;
        System.out.println("average is : "  + average);
        scanner.close();
    }
}

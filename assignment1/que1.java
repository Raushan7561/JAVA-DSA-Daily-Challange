import java.util.Scanner;

public class que1
 {
    public static void main(String arg[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the firsst number: ");
        int num1 = sc.nextInt();
        
        System.out.print("enteer seecondd no: ");
        int num2 = sc.nextInt();

        System.out.print("enter third no: ");
        int num3 = sc.nextInt();

        int average = (num1 +  num2 + num3) / 3;
        System.out.println("average is : "  + average);
        sc.close();
    }
}

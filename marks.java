import java.util.*;

public class marks {
    public static void main(String[] args) {
        Scanner var1 = new Scanner(System.in);
        System.out.println("Marks is:");
        int marks = var1.nextInt();

        String reportCard = marks >=33 ? "PASS" : "FAIL";
        System.out.println(reportCard);
    }
}

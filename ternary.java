
public class ternary {
    public static void main(String[] args) {
        int number = 4;

        //using ternary operator
        String type = ((number%2) == 0)? "EVEN" : "ODD";
        System.out.println(type);
    }
}

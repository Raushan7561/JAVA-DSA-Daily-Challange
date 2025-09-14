import java.util.*;

public class prq {
     public static void sumSecond(int arr[][]){
        int row = 1;   // second row (index starts at 0)
        int sum = 0;

        for(int j = 0; j < arr[row].length; j++){
            sum += arr[row][j];
        }
        System.out.println("The sum of the second row is = " + sum);
    }

    public static void main(String arg[]){
        int arr[][] = { {1,4,9}, {11,4,3}, {2,2,3} };

        sumSecond(arr);
    }
}
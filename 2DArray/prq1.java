import java.util.*;

public class prq1 {
    public static void countArr(int arr[][]){
        int count = 0;

        for(int i= 0; i<arr.length; i++){
            for(int j = 0; j< arr[i].length; j++){
                if(arr[i][j] == 7){
                    count++;
                }
            }
        }
        System.out.println("the total no is: " +count);
    }

    public static void main(String arg[]){
        int arr[][] = { { 4,7,8}, {8,8,7}};
        countArr(arr);
    }
}

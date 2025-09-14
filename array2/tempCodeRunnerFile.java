import java.util.*;

public class byprefixsum {
    public static void maxSum(int numbers[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[numbers.length];

        // Creating the prefix sum array
        prefix[0] = numbers[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + numbers[i];
        }

        // Finding the max subarray sum using prefix array
        for (int i = 0; i < numbers.length; i++) {
            int start = i;

            for (int j = i; j < numbers.length; j++) {
                int end = j;

                // Calculate sum of subarray [start...end]
                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

                // Update maxSum if needed
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }

        System.out.println("Max sum = " + maxSum);
    }

    public static void kadanes(int numbers[]){
        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for (int i = 0; i < numbers.length;i++){
            cs = cs + numbers[i];
            ms = Math.max(cs, ms);
            if(cs < 0){
                cs = 0;
            }
           
        }
    }

    //take input from the user
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
       kadanes(numbers);
        sc.close();
    }
}

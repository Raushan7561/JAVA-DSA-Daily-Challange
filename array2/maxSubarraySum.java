//package array2; // fixed package name (no space)
import java.util.*;

public class  maxSubarraySum {
    public static void maxSum(int numbers[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            int start = i;

            for (int j = i; j < numbers.length; j++) { // j should start from i
                int end = j;
                currSum = 0;

                for (int k = start; k <= end; k++) {
                    currSum += numbers[k]; // fixed to use k, not i
                }

                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Max sum = " + maxSum);
    }

    public static void main(String[] args) {
        int numbers[] = {1, -2, 6, -1, 3}; // fixed typo _1 to -1 and variable name
        maxSum(numbers); // fixed method call
    }
}

import java.util.*;

public class KadansAlgo {

    public static void maxSum(int nums[]) {
        int cs = 0; // Current sum
        int ms = Integer.MIN_VALUE; // Maximum sum

        for (int i = 0; i < nums.length; i++) {
            cs += nums[i]; // Add current element to current sum
            
            if (cs > ms) {
                ms = cs; // Update maximum sum if current sum is greater
            }

            if (cs < 0) {
                cs = 0; // Reset current sum if it becomes negative
            }
        }
        System.out.println("The max subarray sum: " + ms);
    }

    public static void main(String[] args) {
        int nums[] = {-2, -5, -6, -7}; // Initialize the array
        maxSum(nums); // Call the maxSum method
    }
}

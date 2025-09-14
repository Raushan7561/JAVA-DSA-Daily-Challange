import java.util.*;

public class majorityElement {
    public static int[] majorityElement(int[] nums) {   // <-- return int[] not void
        int n = nums.length;
        int[] result = new int[2]; // at most 2 majority elements
        int size = 0;

        for (int i = 0; i < n; i++) {
            int count = 0;

            // count nums[i]
            for (int j = 0; j < n; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }

            if (count > n/3) {
                boolean alreadyAdded = false;
                for (int k = 0; k < size; k++) {
                    if (result[k] == nums[i]) {
                        alreadyAdded = true;
                        break;
                    }
                }

                if (!alreadyAdded) {
                    result[size] = nums[i];
                    size++;
                }
            }

            if (size == 2) break; // no more than 2 answers
        }

        // shrink to actual size
        int[] ans = new int[size];
        for (int i = 0; i < size; i++) {
            ans[i] = result[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 2, 3};
        int[] result1 = majorityElement(nums1);
        for (int x : res1) System.out.print(x + " ");  // Output: 3
        System.out.println();

        int[] nums2 = {1, 1, 1, 3, 3, 2, 2, 2};
        int[] result2 = majorityElement(nums2);
        for (int x : res2) System.out.print(x + " ");  // Output: 1 2
    }
}

// for (int x : res1) System.out.print(x + " ");
// its means following:
// for (int i = 0; i < res1.length; i++) {
//     int x = res1[i];
//     System.out.print(x + " ");
// }


public class binaryser {
    public static int binarySearch(int numbers[], int key) {
        int start = 0, end = numbers.length - 1;

        for (int i = start; i <= end; i++) {
            int mid = (i + end) / 2;

            // comparision
            if (numbers[mid] == key) {
                return mid;
            }
            // Else the element can only be present
            // in right subarray
            if (numbers[mid] < key) {// right
                start = mid + 1;
            } 
            // If element is smaller than mid, then
            // it can only be present in left
            else {// left
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        int numbers[] = { 2, 3, 4, 5, 6, 7, 8, 10 };
        int key = 60;

        System.out.println("the index of the key is : " + binarySearch(numbers, key));
    }
}

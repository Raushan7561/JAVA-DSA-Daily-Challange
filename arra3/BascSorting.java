import java.util.*;

public class BascSorting {
    public static void bubbleSort(int num[]) {
        //     for (int i = 0; i < num.length - 1; i++) {
       //         for (int j = 0; j < num.length - 1 - i; j++) {
     //             if (num[j] > num[j + 1]) {
     //                 // swap
    //                 int temp = num[j];
    //                 num[j] = num[j + 1];
    //                 num[j + 1] = temp;
    //             }
    //         }
    //     }
    // }


        //TIME COMPLEXTY O(n)
    
        for (int i = 0; i < num.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < num.length - 1 - i; j++) {
                if (num[j] > num[j + 1]) {
                    // swap
                    int temp = num[j];
                    num[j] = num[j + 1];
                    num[j + 1] = temp;
                    swapped = true;
                }
            }
            if(!swapped)break;
        }
    }



    public static void printArray(int num[]) {
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();
    }




    public static void selectionSort(int num[]){
        for(int i = 0; i<num.length; i++){
            int minPos = i;
            for(int j = i+1; j<num.length-1; j++){
                if(num[minPos] > num[j]){
                    minPos = j;
                }
            }

            //Swapping
            int temp = num[minPos];
            num[minPos] = num[i];
            num[i] = temp;
        }
    }



    public static void insertionSort(int num[]){
        for(int i = 1; i<num.length; i++){
            int curr = num[i];//current element
            int prev = i - 1;
            // find correct posotion
            while(prev >= 0 && num[prev] > curr){
                num[prev + 1] = num[prev];
                prev--;
            }
            //insertation
            num[prev + 1] = curr;
        }
    }



    public static void countingSort(int num[]){
        //find range
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i<num.length; i++){
            largest = Math.max(largest, num[i]);
        }

        //frequency arry
        int count[]= new int [ largest + 1];
        for(int i = 0; i<num.length; i++){
            count [num[i]]++;
        }

        //sorting
        int j = 0;
        for (int i =0; i<count.length; i++){
            while(count[i] > 0){
                num[j] = i;
                j++;
                count[i]--;
            }
        }
    }



    public static void main(String arg[]) {
        int num[] = {1, 2, 3, 4, 5, 6};
        countingSort(num);
        printArray(num);
    }
}

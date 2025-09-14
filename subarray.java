
public class subarray {
     public static void subarr(int number[]){
        int start = 0;
        int ts = 0;
        for (int i = start ; i < number.length; i++){
             start = number[i];
             for ( int j = i ; j < number.length; j++){
                int end = j;
                for ( int k = i; k <= j; k++){
                    System.out.print(number[k]+" ");
                }
                ts++; //total subarray
                System.out.println();
             }
             System.out.println();
        }
        System.out.println("Total subarray : " + ts);
     }
     public static void main(String[] args) {
         int number[] = { 2, 3, 4, 5, 6, 7, 8, 9, 10};

         subarr(number);
     }
}



public class pair {
    public static void printPair(int number[]){
        int totalPairs = 0;
        for (int i = 0; i<number.length; i++){
            int current = number[i]; // 2, 3, 4, 5, 6, 7 , 8, 10
            for ( int j = i+1; j < number.length; j++){
                System.out.print("(" + current + ", " + number[j] + ")");
                totalPairs++;
            }
            System.out.println();
        }
        System.out.println("total pairs is : " + totalPairs);
    }
    public static void main (String arg[]){
        int number[] = {2, 3, 4, 5, 6, 7 , 8, 10};
        printPair(number);
    }
}

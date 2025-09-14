
public class linear {
    public static int LinearSearch(int numbers[], int key){
        for(int i= 0; i<numbers.length; i++){
            if(numbers[i]== key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int number[] = {2, 3, 4, 6, 7, 8, 20, 10, 14, 16};
        int key = 10;

        int index = LinearSearch(number, key);
            if(index == -1)
            {
                System.out.println("Not found");
            }
            else{
               System.out.println("key is at index: "+index);
            }
    }
}

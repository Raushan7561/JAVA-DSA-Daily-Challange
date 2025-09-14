import java.util.*;

public class array2{

    public static void update ( int marks[]){
        int nonChangable = 10;
        for(int i = 0;  i<marks.length; i++){
            marks[i] = marks[i] + 1;
        }
    }
    public static void main (String args[]){
        int nonChangable = 5;
        int marks[] = { 67 , 68,  69};
        update(marks, nonChangable);
        System.out.println(nonChangable);
        // to print our marks
        for(int i = 0;  i<marks.length; i++){
            System.out.print(marks[i] +" " );
        }
        System.out.println();
    }
}
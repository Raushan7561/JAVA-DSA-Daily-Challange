public class overloading {
    //fun to call sum of 2 numbbers
    // public static int sum(int a , int b) {
    //     return a + b;
    // }   

    // public static int sum(int a , int b , int c) {
    //     return a + b + c;
    // }   


    // func  overloadding using data types
    public static int sum(int a, int b) {
        return a + b;
    }

    public static float sum( float a, float b, float c){
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println("Sum is :" +sum( 5 , 7));
        System.out.println("Sum is: "+ sum( 5.1f , 7.6f , 9.3f));
    }
}

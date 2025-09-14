

public class functionOverloading {
    //sum of 2 numbers
    public static int sum(int a, int b){
        return a+b;
    }

    // //sum of 3 numbers
    // public static int sum(int a, int b,int c){
    //     return a+b+c;
    // }

    //using data types
    //Sum of 2 float 
    public static float sum(float a, float b){
        return a+b;
    }

    //prime number
    public static  boolean isPrime(int n){
        if(n==2){
            return true;
        }

        for(int i=2;i<=Math.sqrt(n);i++){
            if(n % i == 0){
                return false;
            }
        }

        return true;
    }

    //range of prime number
   public static void Primeinrange(int n) {
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println(); // for a newline after printing
    }

    public static void main(String[] args) {
        Primeinrange(20);  // Output: 2 3 5 7 11 13 17 19
    }
}
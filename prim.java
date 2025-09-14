

public class prim {
// public static boolean  isPrime (int n){
//     boolean isPrime = true;
//     for(int i = 2; i <= n - 1; i++){
//         if(n % 2 == 0){
//         return  false;
//         }
//     }
//     return isPrime;
// }

//Optimize method
    public static boolean isPrime(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
// prime between range

    public static void primesInRange(int n) {
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number: ");
        // int n = sc.nextInt();
        // System.out.println("true or false :  " + isPrime(n));
        primesInRange(200);
    }
}

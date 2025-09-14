
public class patternn {

    public static void hollowRectangle(int n, int m) {
        //outer loop
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (i == 1 || i == n || j == 1 || j == m) {
                    System.out.print("*" + "");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void invertedHalf_Pyramid1(int n, int r, int c) {
        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                if (i + j >= n + 1) {
                    System.out.print("*" + "");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void invertedHalf_Pyramid2(int n) {
        for (int i = 1; i <= n; i++) {
            //space
            for (int j = 1; j <= n - i; i++) {
                System.out.print(" ");
            }
            //star
            for (int s = 1; s <= i; s++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void numberHalfPyramid(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= number; j++) {
                if (i + j <= number + 1) {
                    System.out.print(number + " ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(" ");
        }
    }

    public static void invertedHalfPramid2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(j + " ");

            }
            System.out.println();
        }
    }

    public static void zeroone(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print("1" + " ");
                } else {
                    System.out.print("0" + " ");
                }
            }
            System.out.println();
        }
    }

    public static void zeroone2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (i - j >= 0) {
                    if ((i + j) % 2 == 0) {
                        System.out.print("1" + " ");
                    } else {
                        System.out.print("0" + " ");
                    }

                }
            }
            System.out.println();
        }
    }

    public static void hollowRohmbus(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void solidRohmbus(int n) {
        for (int i = 1; i <= n; i++) {
            //space
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public static void diamond(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // hollowRectangle(5, 5);
        // invertedHalf_Pyramid1(5, 5, 5);
        // invertedHalf_Pyramid2(6);
         //numberHalfPyramid(6);
         invertedHalfPramid2(6);
        // zeroone(6);
        // hollowRohmbus(5);
        // solidRohmbus(5);
        //diamond(4);

    }
}

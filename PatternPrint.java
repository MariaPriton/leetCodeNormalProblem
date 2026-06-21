public class PatternPrint {
    public static void main(String[] args) {
        int n = 4;
        printPatternDiamond(n);
        printPatternNUmDiamond(n);
        printPriton();

        leftSharpPiramid(n);
        topSharpPiramid(n);
        pascalTriangle();
        butterFly();
        alphamaticPyramidPrint();
        floydTriangle();
        spiralMatrixPrint();
        hollowDiamondPrint();
        palindromicPiramid();
        zigzagPrint();
        HourglassPattern();
    }

    public static void printPatternDiamond(int n) {

        // Upper half
        for (int i = 1; i <= n; i++) {
            // spaces
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            // stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.print("\n");
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {
            // spaces
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            // stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.print("\n");
        }
    }


    public static void printPatternNUmDiamond(int n) {

        // Upper half
        for (int i = 1; i <= n; i++) {
            // spaces
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            // stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print(i);
            }
            System.out.print("\n");
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {
            // spaces
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            // stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print(i);
            }
            System.out.print("\n");
        }
    }


    public static void printPriton() {
        String[] P = {
                "***** ",
                "*    *",
                "*    *",
                "***** ",
                "*     ",
                "*     ",
                "*     "
        };

        String[] R = {
                "***** ",
                "*    *",
                "*    *",
                "***** ",
                "*   * ",
                "*    *",
                "*     *"
        };

        String[] I = {
                "*****",
                "  *  ",
                "  *  ",
                "  *  ",
                "  *  ",
                "  *  ",
                "*****"
        };

        String[] T = {
                "*****",
                "  *  ",
                "  *  ",
                "  *  ",
                "  *  ",
                "  *  ",
                "  *  "
        };

        String[] O = {
                " **** ",
                "*    *",
                "*    *",
                "*    *",
                "*    *",
                "*    *",
                " **** "
        };

        String[] N = {
                "*    *",
                "**   *",
                "* *  *",
                "*  * *",
                "*   **",
                "*    *",
                "*    *"
        };

        // Print all letters side by side
        for (int i = 0; i < P.length; i++) {
            System.out.println(P[i] + "  " + R[i] + "  " + I[i] + "  " + T[i] + "  " + O[i] + "  " + N[i]);
        }
    }


    public static void leftSharpPiramid(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = n - i; j < n; j++) {
                System.out.print("*");
            }
            System.out.println("\n");
        }

        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = n - i; j < n; j++) {
                System.out.print("*");
            }
            System.out.println("\n");
        }
    }

    public static void topSharpPiramid(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = n - i; j < (n - i) + (2 * i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println("\n");
        }


    }


    public static void print1(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pascalTriangle() {
        int n = 5;
        for (int i = 0; i < n; i++) {
            int num = 1;
            for (int j = 0; j < n - i; j++) System.out.print(" ");
            for (int k = 0; k <= i; k++) {
                System.out.print(num + " ");
                num = num * (i - k) / (k + 1);
            }
            System.out.println();
        }
    }

    public static void butterFly() {
        int n = 5;
        // Upper half
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            for (int j = 1; j <= 2 * (n - i); j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
        // Lower half
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            for (int j = 1; j <= 2 * (n - i); j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }

    public static void alphamaticPyramidPrint() {
        int n = 5;
        for (int i = 0; i < n; i++) {
            for (int j = n; j > i; j--) System.out.print(" ");
            for (int k = 0; k <= i; k++) {
                System.out.print((char) (65 + k) + " ");
            }
            System.out.println();
        }
    }

    public static void floydTriangle() {
        int n = 5, num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num++ + " ");
            }
            System.out.println();
        }
    }

    public static void spiralMatrixPrint() {
        int n = 4;
        int[][] arr = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1, num = 1;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) arr[top][i] = num++;
            top++;
            for (int i = top; i <= bottom; i++) arr[i][right] = num++;
            right--;
            for (int i = right; i >= left; i--) arr[bottom][i] = num++;
            bottom--;
            for (int i = bottom; i >= top; i--) arr[i][left] = num++;
            left++;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.print(arr[i][j] + "\t");
            System.out.println();
        }

    }



    public static void hollowDiamondPrint() {
        int n = 5;
        for(int i=1; i<=n; i++) {
            for(int j=i; j<n; j++) System.out.print(" ");
            System.out.print("*");
            if(i>1) {
                for(int j=1; j<=2*i-3; j++) System.out.print(" ");
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n-1; i>=1; i--) {
            for(int j=i; j<n; j++) System.out.print(" ");
            System.out.print("*");
            if(i>1) {
                for(int j=1; j<=2*i-3; j++) System.out.print(" ");
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public static void palindromicPiramid() {
        int n = 5;
        for(int i=1; i<=n; i++) {
            for(int j=i; j<n; j++) System.out.print(" ");
            for(int j=1; j<=i; j++) System.out.print(j);
            for(int j=i-1; j>=1; j--) System.out.print(j);
            System.out.println();
        }
    }

    public static void zigzagPrint() {
        int n = 9;
        for(int i=1; i<=3; i++) {
            for(int j=1; j<=n; j++) {
                if((i+j)%4==0 || (i==2 && j%4==0))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void HourglassPattern() {
        int n = 5;
        // Upper half
        for(int i=n; i>=1; i--) {
            for(int j=n; j>i; j--) System.out.print(" ");
            for(int j=1; j<=2*i-1; j++) System.out.print("*");
            System.out.println();
        }
        // Lower half
        for(int i=2; i<=n; i++) {
            for(int j=n; j>i; j--) System.out.print(" ");
            for(int j=1; j<=2*i-1; j++) System.out.print("*");
            System.out.println();
        }
    }

}

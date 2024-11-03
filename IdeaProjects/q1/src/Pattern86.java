public class Pattern86 {
    public static void main(String[] args) {
        int n=10;
        for (int i = 1; i <= n ; i++) {
            if (i % 2 != 0) {
                // Print spaces to align the triangle
                for (int j = 1; j <= n - i; j++) {
                    System.out.print(" ");
                }
                // Print numbers from 1 to i
                for (int j = 1; j <= i; j++) {
                    System.out.print(j+" ");
                }
                System.out.println();
            }
        }
    }
}

public class Pattern95 {
    public static void main(String[] args) {
        int n=5;
        for (int i=1;i<=n;i++) {
            if ( i==2&&i%2==0) {
                continue;
            }else {
                int k = 5;
                for (int s = n-i; s > 0; s--) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= i; j++) {
                    System.out.print(k);
                    k--;
                }
                System.out.println();
            }
        }
    }
}

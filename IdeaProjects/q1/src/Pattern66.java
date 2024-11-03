public class Pattern66 {
    public static void main(String[] args) {
        int n=5;
        int d=5;
        char k='E';
        for (int i=1;i<=n;i++){
            for (int j=1;j<=d;j++){
                System.out.print(k);
                k--;
            }
            k+=d;
            d--;
            System.out.println();
        }
    }
}

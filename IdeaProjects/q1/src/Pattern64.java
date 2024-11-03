public class Pattern64 {
    public static void main(String[] args) {
        int n=5;
        int d=5;
        for (int i=1;i<=n;i++){
            for (int j=d;j>=1;j--){
                System.out.print(d);
                d--;
            }
            d=d+n-i;
            System.out.println();
        }
    }
}

public class Pattern65 {
    public static void main(String[] args) {
        int n=5;
        int d=1;
        for (int i=1;i<=n;i++){
            for (int j=5;j>=d;j--){
                System.out.print(j);
            }
            d++;
            System.out.println();
        }
    }
}

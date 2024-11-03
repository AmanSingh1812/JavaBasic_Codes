public class Pattern75 {
    public static void main(String[] args) {
        int n=5;
        int d=5;
        char k='A';
        for (int i=1;i<=n;i++){
            for (int j=1;j<i;j++){
                System.out.print(" ");
            }
            for (int j=1;j<=d;j++){
                System.out.print(k);
                k++;
            }
            k-=d;
            d--;
            System.out.println();
        }
    }
}

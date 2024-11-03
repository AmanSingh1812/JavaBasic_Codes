public class Pattern67 {
    public static void main(String[] args) {
        int n=5;
        int d=5;
        for (int i=1;i<=n;i++){
            for (int j=1;j<d;j++){
                System.out.print(" ");
            }
            d--;
            for (int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

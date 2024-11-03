public class Pattern63 {
    public static void main(String[] args) {
        int n=5;
        int d=5;
        for (int i=n;i>=1;i--){
            for(int j=1;j<=d;j++){
                System.out.print(i);
            }
            d--;
            System.out.println();
        }
    }
}

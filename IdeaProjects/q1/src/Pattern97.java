public class Pattern97 {
    public static void main(String[] args) {
        int n=5;
        int k=5;
        for (int i=0;i<n;i++){

            for (int j=n-i;j>0;j--){
                System.out.print(k);
            }
            k--;
            System.out.println();
        }
    }
}

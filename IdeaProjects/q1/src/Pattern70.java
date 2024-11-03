public class Pattern70 {
    public static void main(String[] args) {
        int n=6;
        char k='A';
        for (int i=1;i<n;i++){
            for (int j=n-i;j>1;j--){
                System.out.print(" ");
            }
            for (int j=1;j<=i;j++){
                System.out.print(" "+k);
            }
            k++;
            System.out.println();
        }
    }
}

public class Pattern61 {
    public static void main(String[] args) {
        int n=5;
        char k='A';
        int  l=5;
        for (int i=1;i<=n;i++){
            for (int j=1;j<=l;j++){
                System.out.print(k);
            }
            k++;
            l--;
            System.out.println();
        }
    }
}

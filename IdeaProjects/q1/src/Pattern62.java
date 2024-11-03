public class Pattern62 {
    public static void main(String[] args) {
        int n=5;
        int l=5;
        char k='A';
        for (int i=1;i<=n;i++){
            for (int j=1;j<=l;j++){
                System.out.print(k);
                k++;
            }
            k-=l;
            l--;
            System.out.println();
        }
    }
}

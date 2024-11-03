public class Pattern90 {
    public static void main(String[] args) {
        int n=5;
        char k='A';
        for (int i=1;i<=n;i++){
            for(int j=i;j<n-1;j++){
                System.out.print(" ");
            }
            for (int j=1;j<=i;j++){
                System.out.print(k+" ");
                k--;
            }
            k+=i+1;
            System.out.println();
        }
    }
}

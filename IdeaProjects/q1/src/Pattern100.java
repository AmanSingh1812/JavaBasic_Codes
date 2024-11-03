public class Pattern100 {
    public static void main(String[] args) {
        int n=5;
        char k='E';
        for (int i=1;i<=n;i++){
            for (int s=n;s>n-i;s--){
                System.out.print(" ");
            }
            for (int j=1;j<=(n+1)-i;j++){
                System.out.print(k);
            }
            k--;
            System.out.println();
        }
    }
}

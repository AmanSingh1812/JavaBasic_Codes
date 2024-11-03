public class Pattern94 {
    public static void main(String[] args) {
        int n=5;
        for (int i=1;i<=n;i++){
            char k='A';
            for (int s=i;s<n;s++){
                System.out.print(" ");
            }
            for (int j=1;j<i;j++){
                System.out.print(k);
                k++;
            }
            for (int j=i;j>=1;j--){
                System.out.print(k);
                k--;
            }
            System.out.println();
        }
    }
}

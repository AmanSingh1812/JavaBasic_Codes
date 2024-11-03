public class Pattern92 {
    public static void main(String[] args) {
        int n=5;
        for (int i=0;i<n;i++){
            char k=(char)('A'+i);
            for (int s=n-i-1;s>0;s--){
                System.out.print(" ");
            }
            for (char j=k;j>='A';j--){
                System.out.print(j);
            }
            for (char j='B';j<=k;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

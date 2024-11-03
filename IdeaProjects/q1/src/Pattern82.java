public class Pattern82 {
    public static void main(String[] args) {
        int n=10;
        char k='A';
        for (int i=1;i<=n;i++){
            if(i%2!=0){
                for (int j=n-i;j>1;j--){
                    System.out.print(" ");
                }
                for (int j = 1; j <=i ; j++) {
                    System.out.print(k+" ");
                }
                k++;
                System.out.println();
            }
        }
    }
}

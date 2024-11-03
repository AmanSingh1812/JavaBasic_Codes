public class Pattern85 {
    public static void main(String[] args) {
        int n=5;
        char k=1;
        for (int i=1;i<=n;i++){
            if (i%2!=0){
                for (int j=1;j<=i;j++) {
                    System.out.print(j);
                }
                System.out.println();
            }else{
                n++;
            }
            k++;
        }
    }
}

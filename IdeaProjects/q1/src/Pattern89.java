public class Pattern89 {
    public static void main(String[] args) {
     int n=5;
        char k='A';
     for (int i=1;i<=n;i++){
         for (int j=i;j>=1;j--){
             System.out.print(k);
             k--;
         }
         k+=i+1;
         System.out.println();
     }
    }
}

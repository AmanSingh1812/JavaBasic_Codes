public class Pattern83 {
    public static void main(String[] args) {
        int n=5;
        char k='A';
        for (int i=1;i<=n;i++){
             if (i%2!=0){
                 if (i!=7){
                     for (int j=1;j<=i;j++) {
                     System.out.print(k);
                    }
                     System.out.println();
                     if(k<'E'){
                         k+=2;
                     }else{
                         k++;
                     }
                 }
             }
                 else{
                 n++;
                }

        }
    }
}

public class CopyEvenNumberElementToAnotherArray {
    public static void main(String[] args) {
        int []a={1,2,3,4,5,6,7,8,9,10};
        int a1=a.length;
        int[]b=new int[a1];
        for (int i=0;i<a1;i++){
            if(i%2!=0) {
                b[i] = a[i];
            }
        }
        for (int x:b){
            System.out.print(x);
        }
    }
}

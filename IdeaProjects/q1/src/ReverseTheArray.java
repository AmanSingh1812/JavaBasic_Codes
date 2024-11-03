public class ReverseTheArray {
    public static void main(String[] args) {
        int []a={1,2,3,4};
        int []b=new int[a.length];
        int i=0;
        int len=a.length;
        while (len>0){
            b[i]=a[len-1];
            i++;
            len--;
        }
        for (int x:b){
            System.out.print(x);
        }
    }
}

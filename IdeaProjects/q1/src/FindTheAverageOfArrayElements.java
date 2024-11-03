public class FindTheAverageOfArrayElements {
    public static void main(String[] args) {
        int a[]={1,23,4,5,66};
        int sum=0;
        for (int i=0;i<a.length;i++){
            sum=sum+a[i];
        }
        System.out.println(sum/a.length);
    }
}

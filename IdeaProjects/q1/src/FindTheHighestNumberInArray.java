import java.util.Scanner;

public class FindTheHighestNumberInArray {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int n=input.nextInt();
        int max=0;
        int a[]=new int[n];
        for (int i = 0; i < n; i++) {
            a[i]=input.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if (a[i]>max){
                max=a[i];
            }
        }
        System.out.println(max);
    }
}

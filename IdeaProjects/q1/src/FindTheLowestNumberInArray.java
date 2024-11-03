import java.util.Scanner;

public class FindTheLowestNumberInArray {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n= input.nextInt();
        int a[]=new int[n];
        for (int i = 0; i < n; i++) {
            a[i]=input.nextInt();
        }
        int low=a[0];
        for (int i = 1; i < n; i++) {
            if (low>a[i]){
                low =a[i];
            }
        }
        System.out.println(low);
    }
}

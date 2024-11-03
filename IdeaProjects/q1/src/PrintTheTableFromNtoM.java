import java.util.Scanner;

public class PrintTheTableFromNtoM {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the number");
        int num=input.nextInt();
        int m=input.nextInt();
        int n=input.nextInt();
         if (m<n) {
            for (int i = m; i < n + 1; i++) {
                System.out.println(num + "*" + i + "=" + num * i);
            }
         }
         else {
             for (int i = m; i >= n; i--) {
                 System.out.println(num + "*" + i + "=" + num * i);
             }
         }
    }
}

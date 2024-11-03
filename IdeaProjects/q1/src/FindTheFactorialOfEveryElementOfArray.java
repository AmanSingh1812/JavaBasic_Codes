import java.util.Scanner;

public class FindTheFactorialOfEveryElementOfArray {
    static int factorial(int x){
        int z=1;
        int i=1;
        while (i<=x){
            z=z*i;
            i++;
        }
        return z;
    }
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int n=input.nextInt();
        int a[]=new int[n];
        for (int i = 0; i < n; i++) {
            a[i]=input.nextInt();
        }
        for (int i = 0; i < n; i++) {
            int f=factorial(a[i]);
            System.out.println(f);
        }
    }
}

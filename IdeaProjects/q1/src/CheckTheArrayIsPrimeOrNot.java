import java.util.Scanner;

public class CheckTheArrayIsPrimeOrNot {
    static boolean isPrime(int x){
        if (x<=1) {
            return false;
        }
            for (int i=2;i < Math.sqrt(x);i++) {
                if (x % i == 0) {
                    return false;
                }
            }
        return true;
    }
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int n=input.nextInt();
        int a[]=new int[n];
        for (int i=0;i<n;i++){
            a[i]=input.nextInt();
        }
        for (int i=0;i<n;i++){
            boolean check=isPrime(a[i]);
            System.out.println(check);
        }
    }
}

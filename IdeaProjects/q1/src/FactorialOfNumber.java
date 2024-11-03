import java.util.Scanner;

public class FactorialOfNumber {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int f=input.nextInt();
        int factorial=1;
        for(int i=f;i>=2;i--){
            factorial=factorial*i;
        }
        System.out.println(factorial);
    }
}

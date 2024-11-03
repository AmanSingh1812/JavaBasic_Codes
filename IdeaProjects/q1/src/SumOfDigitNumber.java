import java.util.Scanner;

public class SumOfDigitNumber {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n= input.nextInt();
        int sum=0;
        while (n>0){
           int digit= n%10;
            sum=sum+digit;
            n/=10;
        }
        System.out.println(sum);
    }
}

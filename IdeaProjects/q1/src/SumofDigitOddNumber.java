import java.util.Scanner;

public class SumofDigitOddNumber {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n= input.nextInt();
        int sum=0;
        int pos=1;
        while (n!=0){
            int digit=n%10;
            if(pos%2==0){
                sum=digit+sum;
            }
            n/=10;
            pos++;
        }
        System.out.println(sum);
    }
}

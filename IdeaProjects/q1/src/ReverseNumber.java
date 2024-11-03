import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int reversed=0;
        while (n !=0){
            int digit = n%10;
            reversed = reversed*10+digit;
            n /= 10;
        }
        System.out.println(reversed);
    }
}

import java.util.Scanner;

public class CheckTheNumberEvenorOdd {
    public static void main(String []args) {
        Scanner input = new Scanner(System.in);
        int i = input.nextInt();
        if(i % 2 == 0) {
            System.out.println("It is a Even Number");
        }else{
            System.out.println("It is odd number");
        }
    }
}

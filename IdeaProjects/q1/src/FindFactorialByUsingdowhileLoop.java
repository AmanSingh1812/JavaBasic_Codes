import java.util.Scanner;

public class FindFactorialByUsingdowhileLoop {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int i=input.nextInt();
        int Fact=1;
        do{
          Fact=Fact*i;
         i--;
        }while(i>=2);
        System.out.println(Fact);
    }
}

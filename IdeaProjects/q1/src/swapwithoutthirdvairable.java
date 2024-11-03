import java.util.Scanner;

public class swapwithoutthirdvairable {
    public static void main(String []args){
        Scanner input= new Scanner(System.in);

        int num1=input.nextInt();
        int num2=input.nextInt();
        Swap(num1,num2);
    }
    static void Swap(int x,int y){
        x=x+y;
        y=x-y;
        x=x-y;
        System.out.println(x+" "+y);

    }
}

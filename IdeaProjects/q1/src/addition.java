import java.util.Scanner;

public class addition{
    public static void main(String []args){
        Scanner input= new Scanner(System.in);
        int a= input.nextInt();
        int b=input.nextInt();
        System.out.println(add(a,b));
    }
    static int add(int x,int y){
        return x+y;
    }
}

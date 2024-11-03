import java.util.Scanner;

public class swap {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        int num1= input.nextInt();
        int num2= input.nextInt();
        Swap(num1,num2);
    }
      static void Swap(int x,int y){
        int z=y;
           y=x;
           x=z;
           System.out.println(x+" "+y);
    }
}

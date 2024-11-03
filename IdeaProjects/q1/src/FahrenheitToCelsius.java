import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        double F= input.nextDouble();
        System.out.println(FtoC(F));
    }
    static double FtoC(double i){
        double c=(i-32)*5/9;
        return c;
    }
}

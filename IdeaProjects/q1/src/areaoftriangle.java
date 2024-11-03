import java.util.Scanner;

public class areaoftriangle {
    public static void main(String []args){
        Scanner input= new Scanner(System.in);
        double base= input.nextDouble();
        double height= input.nextDouble();
        System.out.println(AreaOfTriangle(base, height));
    }
    static double AreaOfTriangle(double b,double h){
        return 0.5*b*h;
    }
}

import java.util.Scanner;

public class average {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        double S1= input.nextDouble();
        double S2= input.nextDouble();
        double S3= input.nextDouble();
        double S4= input.nextDouble();
        double S5= input.nextDouble();
        double Total= input.nextDouble();
        System.out.println(AverageOfSubject(S1,S2,S3,S4,S5,Total));

    }
    static double AverageOfSubject(double a,double b,double c,double d,double e, double total){
        double TotalSub= a+b+c+d+e;
        double Average= TotalSub/total*100;
        return Average;
    }
}

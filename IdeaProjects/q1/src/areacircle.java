import java.util.Scanner;

public class areacircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double radius = input.nextByte();
        System.out.println(Areaofcircle(radius));
    }
    static double Areaofcircle(double radius){
        final double pi= 3.141f;
        return pi*radius*radius;
    }
}

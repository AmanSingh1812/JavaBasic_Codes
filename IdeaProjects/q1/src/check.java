import java.util.Scanner;

public class check {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        int x1 = input.nextInt();
        int y1 = input.nextInt();
        int x2 = input.nextInt();
        int y2 = input.nextInt();
        if(CheckLine(x1,y1,x2,y2)){
            System.out.println("Points ("+x1+","+y1+") and ("+ x2+","+y2+") are not on the same");
        }else{
            System.out.println("Points ("+x1+","+y1+") and ("+ x2+","+y2+") are on the same line");
        }
    }
    static boolean CheckLine(int x1,int y1,int x2,int y2){
        return (x1== x2 && y1==y2);
    }
}

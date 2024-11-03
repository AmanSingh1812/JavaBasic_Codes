import java.util.Scanner;

public class CheckThePoint {
    public static void main(String []args){
        Scanner input= new Scanner(System.in);
        float x1 = input.nextFloat();
        float y1 = input.nextFloat();
        float x2 = input.nextFloat();
        float y2 = input.nextFloat();
        float x3 = input.nextFloat();
        float y3 = input.nextFloat();
        float x4 = input.nextFloat();
        float y4 = input.nextFloat();
        float px = input.nextFloat();
        float py = input.nextFloat();
        if(isInsideWindow(x1,y1,x2,y2,x3,y3,x4,y4,px,py)){
            System.out.println("The Point is inside the window");
        }else {
            System.out.println("The point is outside the window");
        }
    }
    public static float crossProduct(float x1,float y1,float x2,float y2,float x,float y){
        return (x2-x1)*(y-y1)-(y2-y1)*(x-x1);
    }
    public static boolean isInsideWindow(float x1,float y1,float x2,float y2,float x3,float y3,float x4,float y4,float px,float py){
        float cross1= crossProduct(x1,y1,x2,y2,px,py);
        float cross2= crossProduct(x2,y2,x3,y3,px,py);
        float cross3= crossProduct(x3,y3,x4,y4,px,py);
        float cross4= crossProduct(x4,y4,x1,y1,px,py);
        return (cross1>=0 && cross2>=0 && cross3>=0 && cross4>=0) || (cross1<=0 && cross2<=0 && cross3<=0 && cross4<=0);
    }
}

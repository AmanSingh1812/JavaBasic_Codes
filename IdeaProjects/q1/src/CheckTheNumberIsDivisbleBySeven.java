import java.util.Scanner;

public class CheckTheNumberIsDivisbleBySeven {
        public static void main(String []args){
            Scanner input= new Scanner(System.in);
            int i= input.nextInt();
            if(i%7==0){
                System.out.println("It is Divisible by 7");
            }else{
                System.out.println("It is not Divisible by 7");
            }
        }
    }

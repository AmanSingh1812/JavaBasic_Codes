import java.util.Scanner;

public class CheckTheNumberIsPrime {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        boolean isPrime=true;
        if (num<=1){
            isPrime=false;
        }else{
            for(int i=2;i<=Math.sqrt(num);i++){
                if(num%i==0){
                    isPrime=false;
                    break;
                }
            }
        }
        if(isPrime){
            System.out.println("It is Prime number");
        }else{
            System.out.println("It is not a Prime number");
        }
    }
}

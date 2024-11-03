import java.util.Scanner;

public class ConvertDecimalToBinary {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num= input.nextInt();
        int []bin=new int[32];
        int index=0;
       while(num>0){
           bin[index++]=num%2;
           num=num/2;
       }
       for (int i=index-1;i>=0;i--){
           System.out.print(bin[i]);
       }

    }
}

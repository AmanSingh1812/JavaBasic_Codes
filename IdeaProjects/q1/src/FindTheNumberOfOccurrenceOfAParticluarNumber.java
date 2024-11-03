import java.util.Scanner;

public class FindTheNumberOfOccurrenceOfAParticluarNumber {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int n= input.nextInt();
        int a[]=new int [n];
        boolean visited[]= new boolean[n];
        for (int i = 0; i < n; i++) {
            a[i]= input.nextInt();
        }
        int k=input.nextInt();
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] == k) {
                count++;
            }
        }
        System.out.println(k+" Occurrence "+count+" Times In This Array");
    }
}

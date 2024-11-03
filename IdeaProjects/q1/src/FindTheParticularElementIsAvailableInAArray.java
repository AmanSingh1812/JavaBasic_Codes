import java.util.Scanner;

public class FindTheParticularElementIsAvailableInAArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int a[] = new int[n];
        boolean z=false;
        for (int i = 0; i < n; i++) {
            a[i] = input.nextInt();
        }
        int k = input.nextInt();
        for (int i = 0; i < n; i++) {
            if (a[i] == k) {
                z=true;
                break;
            }
        }
        if(z==true){
            System.out.println("Available");
        }else {
            System.out.println("Not Available");
        }
    }
}

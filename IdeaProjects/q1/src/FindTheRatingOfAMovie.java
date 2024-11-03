import java.util.Scanner;

public class FindTheRatingOfAMovie {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int star1=0, star2=0,star3=0,star4=0,star5=0;
        int n=input.nextInt();
        for (int i=1;i<=n;i++){
            System.out.println("Enter the Rating Between 1-5");
            int rating=input.nextInt();
            switch (rating){
                case 1:
                    star1++;
                    break;
                case 2:
                    star2++;
                    break;
                case 3:
                    star3++;
                    break;
                case 4:
                    star4++;
                    break;
                case 5:
                    star5++;
                    break;
                default:
                    System.out.println("Invalid "+rating);
            }
        }
        System.out.println("*--> "+star1);
        System.out.println("**--> "+star2);
        System.out.println("***--> "+star3);
        System.out.println("****--> "+star4);
        System.out.println("*****--> "+star5);
    }
}

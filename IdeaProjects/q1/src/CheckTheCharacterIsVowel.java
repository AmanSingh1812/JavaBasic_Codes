import java.util.Scanner;

public class CheckTheCharacterIsVowel {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        char i = input.next().charAt(0);
        if(i=='i'||i=='o'||i=='u'||i=='e'||i=='a'||i=='I'||i=='O'||i=='U'||i=='E'||i=='A'){
            System.out.println("It is Vowel");
        }else{
            System.out.println("It is not Vowel");
        }
    }
}

import java.util.Scanner;

public class FindTheEachNumberOccurrenceInAnArray {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int n=input.nextInt();
        int a[]=new int[n];
        boolean visited[]= new boolean[n];
        for (int i=0;i<n;i++){
            a[i]=input.nextInt();
        }
        for (int i=0;i<n;i++){
            if(!visited[i]){
                int count=0;
                for (int j=0;j<n;j++){
                    if (a[i]==a[j]){
                        count++;
                        visited[j]=true;
                    }
                }
                System.out.println("The "+a[i]+" Number Occurrence "+count+" Times In This Array");
            }
        }
    }
}

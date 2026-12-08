import java.util.Scanner;

public class pascal1 {
    public static void main(String args[]){
        Scanner in= new Scanner(System.in);
        System.out.println("enter the required row");
        int r = in.nextInt();
        System.out.println("enter the required column");
        int c = in.nextInt();
        int n=r-1,k=c-1;
        int ans=1;
        for(int i=0; i<k;i++){
            ans=ans*(n-1)/(i+1);

        }
        System.out.println("enter the ans " +ans);

    }
}

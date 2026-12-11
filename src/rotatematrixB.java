import java.util.Scanner;

public class rotatematrixB {
public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    int i,n,j;
    System.out.println("enter the no of element");
    n=sc.nextInt(); 1 1 1
    System.out.println("enter the element");
    int [][]matrix= new int[n][n];
            for(i=0;i<=n-1;i++){
                for(j=0;j<=n-1;j++){
matrix[i][j]=sc.nextInt();

                }

            }
            int [][]ans =new int[n][n];
    for(i=0;i<=n-1;i++){
        for(j=0;j<=n-1;j++){
            ans[j][n-1-i]=matrix[i][j];

        }
    }

    for(i=0;i<=n-1;i++){
        for(j=0;j<=n-1;j++) {
            System.out.print(ans[i][j] + " ");
        }
        System.out.println();
        }
}
}

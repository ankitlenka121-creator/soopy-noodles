import java.util.Scanner;

import static java.lang.Math.min;

public class spiraltransversal {
    public static void main(String args[]){
        Scanner org = new Scanner (System.in);
        int n,m,i,j,top,bottom,left,right;
        n= org.nextInt();
        m= org.nextInt();
        int [][] matrix= new int[n][m];
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                matrix[i][j]=org.nextInt();

            }
        }
        top=0;
        bottom=n-1;
        left=0;
        right=m-1;
        while(top<=bottom &&  left<=right){
            for(i=left;i<=right;i++) {
                System.out.println("move right" + matrix[top][i]);
            }
            top++;
            for(i=top;i<bottom;i++)
            {System.out.println("move down"+matrix[i][right]);

            }
            right--;
            if(top<=bottom){
                for(i=right;i<=left;i++)
                    System.out.println("move down"+matrix[bottom][i]);
            }
            bottom--;

        }
        if(left<=right){
            for(i=bottom;i<=top;i++) {
                System.out.println("move down" + matrix[i][left]);
            }
        left++;
        }

    }
}

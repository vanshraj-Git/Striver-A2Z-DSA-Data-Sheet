//Pattern 22
/* min = Minimum distance from each side < n - min (for each index);
5 5 5 5 5 5 5 5 5 
5 4 4 4 4 4 4 4 5 
5 4 3 3 3 3 3 4 5 
5 4 3 2 2 2 3 4 5
5 4 3 2 1 2 3 4 5 
5 4 3 2 2 2 3 4 5 
5 4 3 3 3 3 3 4 5
5 4 4 4 4 4 4 4 5 
5 5 5 5 5 5 5 5 5 
 */

import java.util.Scanner;
public class pattern22{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        int Org_n = n;
        n=n*2;
        for(int i=0;i<=n-2;i++){
            for(int j=0;j<=n-2;j++){
                int pos = Org_n - Math.min(Math.min(i,j),Math.min(n-2-i,n-2-j));
                System.out.print(pos+" ");
        }
        System.out.println();
    }
        sc.close();
    }
}

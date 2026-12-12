//Pattern 5
/*
*****
****
***
**
*
 */

import java.util.Scanner;
public class Pattern05{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i = 1 ; i<=n ; i++){
            System.out.println();
            for(int j =n;j>=i;j--){
                System.out.print("* ");
            }
        }
        sc.close();
    }    
}

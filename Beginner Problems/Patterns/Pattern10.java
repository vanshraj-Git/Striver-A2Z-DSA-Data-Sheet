//Pattern 10
/*
*
**
***
****
*****
****
***
**
*
 */

import java.util.Scanner;
public class Pattern10{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i =1;i<=n;i++){
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
        System.out.println("");
        }
        for(int i =1;i<=n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print("*");
            }
        System.out.println("");
        }
        sc.close();
    }
}

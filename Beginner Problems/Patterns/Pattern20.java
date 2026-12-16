//Pattern 20
/*
*        *  [1,8,1]
**      **  [2,6,2]
***    ***  [3,4,3]
****  ****  [4,2,4]
**********  [5,0,5]
****  ****  [4,2,4]
***    ***  [3,4,3]
**      **  [2,6,2]
*        *  [1,8,1]

 */

import java.util.Scanner;
public class pattern20{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            for(int j=0;j<n*2-i*2;j++){
                System.out.print(" ");
            }
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=i*2;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}

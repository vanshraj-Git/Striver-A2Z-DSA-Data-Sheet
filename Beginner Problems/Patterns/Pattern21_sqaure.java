//Pattern 21
/*
***** [5,0,0]
*   * [1,3,1]
*   * [1,3,1]
*   * [1,3,1]
***** [5,0,0]
 */

import java.util.Scanner;
public class pattern1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            if(i==1 || i==n){
                for(int j=1;j<=n;j++){
                    System.out.print("*");
                }
                System.out.println();
            }else{
                for(int j=1;j<=1;j++){
                  System.out.print("*");  
                }
                for(int j=1;j<=n-2;j++){
                  System.out.print(" ");  
                }
                for(int j=n;j<=n;j++){
                  System.out.print("*");  
                }
                System.out.println();
            }
        }
        sc.close();
    }
}

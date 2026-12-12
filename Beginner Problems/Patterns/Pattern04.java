//Pattern 4
/*
1
22
333
4444
55555
 */

import java.util.Scanner;
public class Pattern04{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i =1;i<=n;i++){
            System.out.println();
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
        }
        sc.close();
    }
}

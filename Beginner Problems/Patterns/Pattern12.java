//Pattern 12
/*
1        1  [1,8,1]
12      21  [2,6,2]
123    321  [3,4,3]
1234  4321  [4,2,4]
1234554321  [5,0,5]
 */

import java.util.Scanner;
public class pattern12{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int j=n*2-i*2;j>0;j--){
                System.out.print(" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            System.out.println();
        }
        sc.close();
    }
}

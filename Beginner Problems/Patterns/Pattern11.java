//Pattern 11
/*
1
0 1 
1 0 1 
0 1 0 1 
1 0 1 0 1
 */

import java.util.Scanner;
public class pattern11{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        int start=1;
        for(int i =1;i<=n;i++){
            if(i%2==0){
                    start =0;
                }else{
                    start =1;
                }
            for(int j=0;j<i;j++){
                System.out.print(start);
                start = 1 - start;
            }
        System.out.println("");
        }
        sc.close();
    }
}

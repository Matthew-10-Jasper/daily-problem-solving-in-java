import java.util.*;
public class NumButterfly{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=0;j<i;j++){
                System.out.print(j+1);
            }
            for(int j=0;j<(2*n)-(2*i);j++){
                System.out.print(" ");
            }
            for(int j=i-1;j>=0;j--){
                System.out.print(j+1);
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
            for(int j=0;j<i;j++){
                System.out.print(j+1);
            }
            for(int j=0;j<(2*n)-(2*i);j++){
                System.out.print(" ");
            }
            for(int j=i-1;j>=0;j--){
                System.out.print(j+1);
            }
            System.out.println();
        }
        sc.close();
    }
}
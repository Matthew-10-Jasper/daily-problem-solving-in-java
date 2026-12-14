import java.util.*;
public class StarDash{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<=n-i;j++){
                System.out.print(" ");
            }
            if(i%2==0){
                for(int j=0;j<=i;j++){
                    System.out.print("*");
                }
            }
            else{
                for(int j=0;j<=i;j++){
                    System.out.print("-");
                }
            }
            System.out.println();
        }
        for(int i=n-2;i>=0;i--){
            for(int j=0;j<=n-i;j++){
                System.out.print(" ");
            }
            if(i%2==0){
                for(int j=0;j<=i;j++){
                    System.out.print("*");
                }
            }
            else{
                for(int j=0;j<=i;j++){
                    System.out.print("-");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
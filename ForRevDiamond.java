import java.util.*;
public class ForRevDiamond {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            if(i==1){
                System.out.print(" 1");
            }
            else{
                for(int j=i;j>=1;j--){
                    System.out.print(j+" ");
                }
                for(int j=1;j<=i;j++){
                    System.out.print(j+" ");
                }
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            if(i==1){
                System.out.print(" 1");
            }
            else{
                for(int j=i;j>=1;j--){
                    System.out.print(j+" ");
                }
                for(int j=1;j<=i;j++){
                    System.out.print(j+" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}

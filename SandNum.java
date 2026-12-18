import java.util.*;
public class SandNum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=n;i>0;i--){
            for(int j=0;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                if(j<=i){
                    System.out.print(j);
                }
                else{
                    System.out.print(2*i-j);
                }
            }
            System.out.println();
        }
        for(int i=2;i<=n;i++){
            for(int j=0;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                if(j<=i){
                    System.out.print(j);
                }
                else{
                    System.out.print(2*i-j);
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
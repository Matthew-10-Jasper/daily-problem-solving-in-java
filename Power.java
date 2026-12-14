import java.util.*;
public class Power{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<=n;i++){
            for(int j=i;j>=0;j--){
                System.out.print((int)Math.pow(2,j)+" ");
            }
            System.out.println();
        }
        sc.close();
    }
} 

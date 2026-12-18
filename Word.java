import java.util.*;
public class Word{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        int n = sc.nextInt();
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<=i;j++){
                System.out.print(s.charAt(j)+" ");
            }
            System.out.println();
        }
        for(int i=1;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(s.charAt(j)+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
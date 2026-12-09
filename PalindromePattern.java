import java.util.*;
public class PalindromePattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=2*i-1;j++){
                if(j<=i){
                    System.out.print(s.charAt(j-1)+" ");
                }
                else{
                    System.out.print(s.charAt(2*i-j-1)+" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}

import java.util.*;

public class NoPyramidPalindrome {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      for(int i=1;i<=n;i++){
        int k = i-1;
        for(int j=1;j<=n-i;j++){
          System.out.print(" ");
        }
        for(int j=1;j<=2*i-1;j++){
          if(j<=i){
            k++;
            System.out.print(k);
          }
          else{
            k--;
            System.out.print(k);
          }
        }
        System.out.println();
      }
      sc.close();
    }
}

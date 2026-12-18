import java.util.*;
public class NumberProductReverse {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = 4*n +1;
        for(int i=0;i<n;i++){
            s-=4;
            int j = s;
            while(j<s+4){
                if(j==s+3){
                    System.out.print(j);
                }
                else{
                    System.out.print(j+"*");
                }
                j+=1;
            }
            System.out.println();
        }
        sc.close();
    }
}

import java.util.*;
public class OddNumber{
    static int odd(int l,int r){
        int first = (l % 2 == 0) ? l + 1 : l;
        int last = (r % 2 == 0) ? r - 1 : r;
        int n = (last - first) / 2 + 1;
        int sum = n * (first + last) / 2;
        return sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = 1;
        for(int i=1;i<=n;i++){
            int m = (i==1)?1:2*(i-1);
            int[] arr = new int[m];
            int l = 0;
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<m;j++){
                arr[j]=k;
                k+=2;
            }
            for(int j=1;j<=2*i-1;j++){
                if(j==i){
                    int ans = odd(arr[0],arr[m-1]);
                    System.out.print(ans+" ");
                }
                else{
                    System.out.print(arr[l++]+" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}

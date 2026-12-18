import java.util.*;
public class NumberProduct{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = 1;
        for(int i=0;i<n;i++){
            if(i%2==0){
                for(int j=0;j<n;j++){
                    if(j==n-1){
                        System.out.print(s);
                    }
                    else{
                        System.out.print(s+"*");
                    }
                    s+=1;
                }
                s+= n;
            }
            else{
                for(int j=0;j<n;j++){
                    if(j==n-1){
                        System.out.print(s);
                    }
                    else{
                        System.out.print(s+"*");
                    }
                    s+=1;
                }
                s-=(2*n);
            }
            System.out.println();
        }
        sc.close();
    }
}
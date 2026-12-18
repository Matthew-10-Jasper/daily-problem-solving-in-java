import java.util.*;
public class Alnum{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.print((char)('A'+(i-1))+" ");
            System.out.print(2*n -i+" ");
            System.out.print((char)('A'+(n+i-1))+" ");
            System.out.print(i+" ");
            System.out.println();
        }
    sc.close();
    }
}
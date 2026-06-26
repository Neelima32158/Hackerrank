import java.util.*;
public class Sloution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int N=sc.nextInt();
            int K=sc.nextInt();
            String num=sc.next();
            long maxProduct=0;
            for(int i=0;i<=N-K;i++){
                long product=1;
                for(int j=i;j<i+K;j++){
                    int digit=num.charAt(j)-'0';
                    product=product*digit;
                }
                if(product>maxProduct){
                    maxProduct=product;
                }
            }
            System.out.println(maxProduct);
        }
        sc.close();
    }
}
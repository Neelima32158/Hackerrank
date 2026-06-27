import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        BigInteger sum=BigInteger.ZERO;
        for(int i=0;i<N;i++){
            BigInteger num=new BigInteger(sc.next());
            sum=sum.add(num);
        }
        String result=sum.toString();
        System.out.println(result.substring(0,10));
    }
}
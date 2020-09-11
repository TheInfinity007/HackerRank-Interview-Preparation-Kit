// Problem Link
// https://www.hackerrank.com/challenges/making-candies/problem?h_l=interview&playlist_slugs%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D=search

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {

    // Complete the minimumPasses function below.
    static long minimumPasses(long m, long w, long p, long n) {
        long days, candy, answer, daysNeeded;
        days = 0;
        candy = 0;
        answer = (long)Math.ceil((double)n/(m*w));

        
        



        // long count = 0, bal = 0, passes = 0, min = n;
        // while(count < n){
        //     passes++;
        //     count = ((m*w) + bal);
        //     System.out.println("Count = " + count +" "+ m +" "+ w);
        //     if(count >= n) break;
        //     long temp = (long)Math.ceil((double)(n-count)/(m*w));
        //     System.out.println("    "+temp);
        //     if(passes + temp < min){
        //         min = passes+temp;
        //     }
        //     bal = count%p;
        //     count = count/p;
        //     System.out.println("    p = " + count +" "+ bal + " " + temp + " " + min);
        //     long diff = Math.abs(m-w);
        //     System.out.println(diff);
        //     if(diff <= 1){
        //         if(diff == 0){
        //             m += count/2;
        //             w += count/2;  
        //             count = count%2;
        //             m += count;
        //         }else{
        //             m += count/2;
        //             w += count/2;
        //             count = count%2;
        //             if(m > w){
        //                 w += count;
        //             }else{
        //                 m += count;
        //             }
        //         }
        //         System.out.println("    m " + m + " w "+ w + " count " + count);
        //     }else if(m > w){
        //         // Make both equal
        //         diff = m-w;
        //         if(diff >= count){
        //             w += count;
        //         }else{
        //             // Make both equal
        //             w += (count-diff);
        //             count -= diff;
        //             w += count/2;
        //             m += count/2;
        //             count = count%2;
        //             m += count;
        //         }
        //     }else{
        //         //w > m
        //         diff = w-m;
        //         if(diff >= count){
        //             m += count;
        //         }else{
        //             m += (count-diff);
        //             count -= diff;
        //             w += count/2;
        //             m += count/2;
        //             count = count%2;
        //             m += count;
        //         }
        //     }
        //     System.out.println("    m " + m + " w "+ w);            
        // }
        // System.out.println(min + " " + passes);
        // System.out.println(Math.ceil((double)7/6));
        // if(min < passes) return min;
        return answer;

    }

    public static String input = "3 1 2 12"; //Sol - 3
    public static String input1 = "1 2 1 60"; //Sol - 4
    public static String input2 = "1 1 6 45"; //Sol - 4
    private static final Scanner scanner = new Scanner(input);

    public static void main(String[] args) throws IOException {
        // BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] mwpn = scanner.nextLine().split(" ");

        long m = Long.parseLong(mwpn[0]);

        long w = Long.parseLong(mwpn[1]);

        long p = Long.parseLong(mwpn[2]);

        long n = Long.parseLong(mwpn[3]);

        long result = minimumPasses(m, w, p, n);
        System.out.println(result);
        // bufferedWriter.write(String.valueOf(result));
        // bufferedWriter.newLine();

        // bufferedWriter.close();

        scanner.close();
    }
}

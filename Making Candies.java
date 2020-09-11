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
        long days, candy, answer, daysNeeded, diff, available, purchase, rest, remainingCandy, remainingDays;
        days = 0;
        candy = 0;
        answer = (long)Math.ceil((double)n/(m*w));

        while(days < answer){
            if(p > candy){  //More candy required to buy m or w
                daysNeeded = (long)Math.ceil((double)(p-candy)/(m*w));   //min days required to buy atleast one item
                //No of candies after daysneeded days
                candy += daysNeeded*m*w;
                days += daysNeeded;
            }

            diff = Math.abs(m-w);
            available = candy/p;    //max no of items we can buy
            purchase = Math.min(diff, available);   

            // Equalling the m and w by purchasing that item which has less number
            if(m < w){
                m += purchase;
            }else{
                w += purchase;
            }

            // distributing the remaining no of items
            rest = available-purchase;
            m += rest/2;
            w += rest-rest/2;

            // candies remaining after buying the items
            candy -= (available*p);

            // new count of candies
            candy += (m*w);
            days++;

            // if we have more candy than required then the remaining days will be 0;
            remainingCandy = Math.max(n-candy, 0);
            remainingDays = (long)Math.ceil((double)remainingCandy/(m*w));

            answer = Math.min(answer, days+remainingDays);
        }

      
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

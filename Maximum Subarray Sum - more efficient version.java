// Problem link
// https://www.hackerrank.com/challenges/maximum-subarray-sum/problem?h_l=interview&playlist_slugs%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D=search

// Here i am using the treeset which is a self balancing tree.

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {

    // Complete the maximumSum function below.
    static long maximumSum(long[] a, long m) {
        int i, j;
        long mod = 0, currSum = -1, maxSum = -1;
        
        currSum = 0;
        TreeSet<Long> prefix = new TreeSet<Long>();
        for(i = 0; i < a.length; i++){
            currSum = (currSum + (a[i]%m))%m;
            maxSum = max(currSum, maxSum);
            Long maxStill = prefix.higher(currSum); //Find the values just greater than currSum from the prefix
            if(maxStill != null){
                maxSum = max(maxSum, (currSum-maxStill+m)%m);
            }
            prefix.add(currSum);
        }
        
        return maxSum;
    }

    public static long max(long a, long b){
        if(a > b) return a;
        return b;
    }

    public static String input = "1\n5 7\n3 3 9 9 5";
    private static final Scanner scanner = new Scanner(input);

    public static void main(String[] args) throws IOException {
        // BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int q = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int qItr = 0; qItr < q; qItr++) {
            String[] nm = scanner.nextLine().split(" ");

            int n = Integer.parseInt(nm[0]);

            long m = Long.parseLong(nm[1]);

            long[] a = new long[n];

            String[] aItems = scanner.nextLine().split(" ");
            scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

            for (int i = 0; i < n; i++) {
                long aItem = Long.parseLong(aItems[i]);
                a[i] = aItem;
            }

            long result = maximumSum(a, m);
            System.out.println(result);

            // bufferedWriter.write(String.valueOf(result));
            // bufferedWriter.newLine();
        }

        // bufferedWriter.close();

        scanner.close();
    }
}


class Node{
    long data = -1;
    Node right = null, left = null;
    Node(){};
    Node(long data){
        this.data = data;
    }
}

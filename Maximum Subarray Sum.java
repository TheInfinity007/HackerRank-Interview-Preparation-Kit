// Problem link
// https://www.hackerrank.com/challenges/maximum-subarray-sum/problem?h_l=interview&playlist_slugs%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D=search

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
        long mod = 0, maxStill = -999, justMax = -1;
        long prefix[] = new long[a.length];
        for(i = 0; i < a.length; i++){
            mod = (a[i]%m + mod)%m;
            prefix[i] = mod;
        }
        for(long temp : prefix){
            System.out.print(temp + " ");
        }
        System.out.println();



        mod = 0;
        for(i = 0; i < a.length; i++){
            // if there no greater element previously then do not run the loop
            if(maxStill > prefix[i] && i > 0){
                justMax = prefix[i-1];
                //we have to find the smallest number which is greater than prefix[i] between the index 0 to i-1
                for(j = i-1; j >= 0; j--){
                    if(prefix[j] < justMax && prefix[j] > prefix[i]){
                        justMax = prefix[i];
                    }
                    if((justMax-prefix[i]) == 1) break;
                    // mod = max(mod, (prefix[i]-prefix[j] + m)%m);
                }
                mod = max(mod, (prefix[i]-justMax + m )%m);
            }
            mod = max(mod, prefix[i]);
            if(mod > maxStill){
                maxStill = mod;
            }
        }


        System.out.println();
        return mod;

    }

    public static long search(Node node, long key){
        if(node != null){
            if(node.data < key){
                if(node.right == null) return -1;
                
                return search(node.right, key);
            }
            if(node.data > key){
                if(node.left == null) return node.data;
                return search(node.left, key);
            }
            if(node.data == key){
                if(node.right == null) return -1;
                return search(node.right, key);
            }
        }
        return -1;
    }
    public static Node getUpperBound(Node node, long key){
        if(node != null){
            if(node.data < key){
                if(node.right == null) return null;
                Node res = getUpperBound(node.right, key);
                if(res != null){
                    return res;
                }
                return null;
            }
            if(node.data > key){
                if(getUpperBound(node.left, key) != null){
                    return getUpperBound(node.left, key);
                }
                return node;
            }
            if(node.data == key){
                if(node.right == null) return null;
                return getUpperBound(node.right, key);
            }
        }
        return null;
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
    long data;
    Node right, left;
`   left = right = null;
    Node(){};
    Node(long data){
        this.data = data;
    }
}

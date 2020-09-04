// problem link
// https://www.hackerrank.com/challenges/triple-sum/problem?h_l=interview&playlist_slugs%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D=search

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {

    // Complete the triplets function below.
    static long triplets(int[] a, int[] b, int[] c) {

        // Remove duplicates from array and sort
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for(int x: a)
            map.put(x, null);
        Integer a1[] = map.keySet().toArray(new Integer[0]);
        map.clear();
        for(int x: b)
            map.put(x, null);
        Integer b1[] = map.keySet().toArray(new Integer[0]);
        map.clear();
        for(int x: c)
            map.put(x, null);
        Integer c1[] = map.keySet().toArray(new Integer[0]);

        Arrays.sort(a1);
        Arrays.sort(b1);
        Arrays.sort(c1);


        Integer arr[] = {1,3,3,3,4,6};
        System.out.println(getUpperBound(arr, 8));

        int i, mid, left, right, index1, index2, j;
        long total = 0, num1, num2, count;
        total = 0;
        for(i = 0; i < b1.length; i++){
            num1 = b1[i];
            index1 = getUpperBound(a1, num1);
            index2 = getUpperBound(c1, num1);
            if(index1 > -1 && index2 > -1){
                total = total + ((long)(++index1) * (long)(++index2));
            }
        }
        return total;
    }
    public static int getLowerBound(Integer arr[], long key){
        int left = 0, right = arr.length, mid, res = -1;
        while(left < right){
            mid = (left+right)/2;
            if(arr[mid] < key){
                left = mid+1;
                res = mid+1;
            }
            else{
                res = mid;
                right = mid;
            }
        }
        if(res >= arr.length)
            return -1;
        return res;
    }

    public static int getUpperBound(Integer arr[], long key){
        int left = 0, right = arr.length, mid, res = -1;
        while(left < right){        //Similar to upper bound but not exact
            mid = (left + right)/2;
            if(arr[mid] > key){
                right = mid;
            }
            else{
                res = mid;
                left = mid+1;
            }
        }
        return res;
    }

    public static String input = "3 2 3\n1 3 5\n2 3\n1 2 3";
    public static String input1 = "3 3 3\n1 4 5\n2 3 3\n1 2 3";
    public static String input2 = "4 3 4\n1 3 5 7\n5 7 9\n7 9 11 13";

    private static final Scanner scanner = new Scanner(input1);

    public static void main(String[] args) throws IOException {
        // BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] lenaLenbLenc = scanner.nextLine().split(" ");

        int lena = Integer.parseInt(lenaLenbLenc[0]);

        int lenb = Integer.parseInt(lenaLenbLenc[1]);

        int lenc = Integer.parseInt(lenaLenbLenc[2]);

        int[] arra = new int[lena];

        String[] arraItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < lena; i++) {
            int arraItem = Integer.parseInt(arraItems[i]);
            arra[i] = arraItem;
        }

        int[] arrb = new int[lenb];

        String[] arrbItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < lenb; i++) {
            int arrbItem = Integer.parseInt(arrbItems[i]);
            arrb[i] = arrbItem;
        }

        int[] arrc = new int[lenc];

        String[] arrcItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < lenc; i++) {
            int arrcItem = Integer.parseInt(arrcItems[i]);
            arrc[i] = arrcItem;
        }

        long ans = triplets(arra, arrb, arrc);
        System.out.println("\nSolution " + ans);

        // bufferedWriter.write(String.valueOf(ans));
        // bufferedWriter.newLine();

        // bufferedWriter.close();

        scanner.close();
    }
}

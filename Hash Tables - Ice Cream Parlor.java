// Problem Link
// https://www.hackerrank.com/challenges/ctci-ice-cream-parlor/problem?h_l=interview&playlist_slugs%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D=search


import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Solution {

    // Complete the whatFlavors function below.
    static void whatFlavors(int[] cost, int money) {
        int i, j, bal;
        
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        // If there are duplicates in the array the hashmap stores the index of the number which came later
        for(i = 0; i < cost.length; i++){
            map.put(cost[i], i);
        }

        printArray(cost);
        System.out.println(map);

        for(i = 0; i < cost.length; i++){
            if(cost[i] >= money)
                continue;
            bal = money-cost[i];
            System.out.println(bal);
            if(map.containsKey(bal) && i != map.get(bal)){
                if(bal != cost[i]){
                    if(map.get(bal) < i)
                        System.out.println(map.get(bal)+1 + " " + (i+1));  
                    else
                        System.out.println(i+1 + " " + (map.get(bal)+1));  
                }else
                    System.out.println(i+1 + " " + (map.get(bal)+1));
                return;
            }
        }

    }

    // public static String input = "1\n4\n5\n2 4 5 1 2";
    public static String input = "1\n8\n5\n4 3 2 5 7";
    private static final Scanner scanner = new Scanner(input);

    public static void main(String[] args) {
        int t = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int tItr = 0; tItr < t; tItr++) {
            int money = scanner.nextInt();
            scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

            int n = scanner.nextInt();
            scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

            int[] cost = new int[n];

            String[] costItems = scanner.nextLine().split(" ");
            scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

            for (int i = 0; i < n; i++) {
                int costItem = Integer.parseInt(costItems[i]);
                cost[i] = costItem;
            }

            whatFlavors(cost, money);
        }

        scanner.close();
    }

    public static void printArray(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

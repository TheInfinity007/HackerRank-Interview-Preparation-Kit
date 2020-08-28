// Problem Link
// https://www.hackerrank.com/challenges/minimum-time-required/problem?h_l=interview&playlist_slugs%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D=search

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Solution {

    // Complete the minTime function below.
    static long minTime(long[] machines, long goal) {

        if(goal == 0){
            return 0;
        }

        long fastestMachine = machines[0];
        long slowestMachine = machines[0];
        long count = 0;
        int i = 0;
        long days = 0;

        for(i = 1; i < machines.length; i++){
            if(machines[i] < fastestMachine)
                fastestMachine = machines[i];
            if(machines[i] > slowestMachine){
                slowestMachine = machines[i];
            }
        }

        //Minimum days required or lowerBound
        //if all the machines are the fastest machines
        long lower = (goal*fastestMachine)/machines.length-1;    

        //Maximum days required or upperBound
        //if all the machines are the smallest machines
        long upper = (goal*slowestMachine)/machines.length;

        System.out.println(lower +" "+ upper);

        while(lower < upper){
            long mid = (lower+upper)/2;
            count = 0;
            for(i = 0; i < machines.length; i++){
                count += mid/machines[i];
            }
            
            if(count < goal){
                days = mid+1;
                lower = mid+1;
            }
            else{   
                upper = mid;
                days = mid;
            }
            System.out.println(mid +" "+ count +" "+ days);
        }
        return days;
    }


    public static String input = "3 10\n2 3 2";
    public static String input1 = "3 12\n4 5 6";
    private static final Scanner scanner = new Scanner(input1);

    public static void main(String[] args) throws IOException {
        // BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] nGoal = scanner.nextLine().split(" ");

        int n = Integer.parseInt(nGoal[0]);

        long goal = Long.parseLong(nGoal[1]);

        long[] machines = new long[n];

        String[] machinesItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < n; i++) {
            long machinesItem = Long.parseLong(machinesItems[i]);
            machines[i] = machinesItem;
        }

        long ans = minTime(machines, goal);
        System.out.println(ans);

        // bufferedWriter.write(String.valueOf(ans));
        // bufferedWriter.newLine();

        // bufferedWriter.close();

        scanner.close();
    }
}

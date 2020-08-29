import java.io.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;

public class Solution {

    /*
     * Complete the swapNodes function below.
     */
    static int[][] swapNodes(int[][] indexes, int[] queries) {
        /*
         * Write your code here.
         */
        int n = indexes.length; //No of nodes
        Node head = createBinaryTree(indexes);



    }

    static Node createBinaryTree(int [][] indexes){
        
        Node head = new Node(1);
        return head;
    }

    public static String input = "3\n2 3\n-1 -1\n-1 -1\n2\n1\n1";
    private static final Scanner scanner = new Scanner(input);

    public static void main(String[] args) throws IOException {
        // BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(scanner.nextLine().trim());

        int[][] indexes = new int[n][2];

        for (int indexesRowItr = 0; indexesRowItr < n; indexesRowItr++) {
            String[] indexesRowItems = scanner.nextLine().split(" ");

            for (int indexesColumnItr = 0; indexesColumnItr < 2; indexesColumnItr++) {
                int indexesItem = Integer.parseInt(indexesRowItems[indexesColumnItr].trim());
                indexes[indexesRowItr][indexesColumnItr] = indexesItem;
            }
        }

        int queriesCount = Integer.parseInt(scanner.nextLine().trim());

        int[] queries = new int[queriesCount];

        for (int queriesItr = 0; queriesItr < queriesCount; queriesItr++) {
            int queriesItem = Integer.parseInt(scanner.nextLine().trim());
            queries[queriesItr] = queriesItem;
        }

        int[][] result = swapNodes(indexes, queries);

        for(int[] i: result){
            for(int j: i){
                System.out.print(j + " ");
            }
            System.out.println();
        }

        for (int resultRowItr = 0; resultRowItr < result.length; resultRowItr++) {
            for (int resultColumnItr = 0; resultColumnItr < result[resultRowItr].length; resultColumnItr++) {
                // bufferedWriter.write(String.valueOf(result[resultRowItr][resultColumnItr]));

                if (resultColumnItr != result[resultRowItr].length - 1) {
                    // bufferedWriter.write(" ");
                }
            }

            if (resultRowItr != result.length - 1) {
                // bufferedWriter.write("\n");
            }
        }

        // bufferedWriter.newLine();

        // bufferedWriter.close();
    }
}

class Node{
    int data;
    Node left;
    Node right;
    Node(){};
    Node(int d){
        data = d;
    }
}

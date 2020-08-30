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
        Arrays.sort(queries);
        Queue<Node> q = new LinkedList<Node>();
        Node curr;
        int depth = 1, i = 0;
        HashMap<Integer, Integer>map = new HashMap<Integer, Integer>();
        for(i = 0; i < queries.length; i++){
            if(!map.containsKey(queries[i])){
                map.put(queries[i], 1);
            }else{
                map.remove(queries[i]);
            }
        }
        System.out.println(map);
        Integer keys[]  = map.keySet().toArray(new Integer[0]);
        Arrays.sort(keys);
        System.out.println("Keys = " + Arrays.toString(keys));
        
        q.add(head);
        q.add(null);
        while(i < keys.length && q.size() != 0){
            curr = q.poll();
            if(curr == null){
                depth++;
            }
            else{
                if(depth == queries[i]){
                    Node temp = curr.left;
                    curr.left = curr.right;
                    curr.right = temp;
                    
                    if(q.peek() == null){
                        i++;
                    }
                }
                if(curr.left != null)
                    q.add(curr.left);
                if(curr.right != null)
                    q.add(curr.right);
                if(q.peek() == null){
                    q.add(null);
                }
            }
                
        }
        return indexes;

    }

    static Node createBinaryTree(int [][] indexes){
        Queue<Node> q = new LinkedList<Node>();
        Node head = new Node(1);
        Node curr = head;
        int n = indexes.length;
        int i;
        for(i = 0; i < n; i++){
            if(indexes[i][0] != -1){
                curr.left = new Node(indexes[i][0]);
                q.add(curr.left);
            }else{
                curr.left = null;
            }
            if(indexes[i][1] != -1){
                curr.right = new Node(indexes[i][1]);
                q.add(curr.right);
            }else{
                curr.left = null;
            }
            curr = q.poll();
        }
        return head;
    }

    public static String input = "3\n2 3\n-1 -1\n-1 -1\n2\n1\n1";
    public static String input1 = "5\n2 3\n-1 4\n-1 5\n-1 -1\n-1 -1\n1\n2";
    public static String input2 = "11\n2 3\n4 -1\n5 -1\n6 -1\n7 8\n-1 9\n-1 -1\n10 11\n-1 -1\n-1 -1\n-1 -1\n2\n2\n4";
    private static final Scanner scanner = new Scanner(input2);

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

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
        int depth = 1, i = 0;
        // int result[][] = new int[queries.length][n];

        System.out.println("Input Array: ");
        for(int a[]: indexes){
            for(int b: a){
                System.out.print(b + " ");
            }
            System.out.println();
        }

        Node head = createBinaryTree(indexes);
  

        


        printLevelWise(head);

        // for(int j = 0; j < queries.length; j++){
        //     swapAtLevel(head, queries[i]);
        //     traverseInorder(result, head);
        //     row++;
        //     col = 0;
        // }

        
        System.out.println();
        return indexes;

    }

    static void swapAtLevel(Node head, int depth){
        Queue<Node> q = new LinkedList<Node>();
        Node curr;
        int d = 1;
        q.add(head);
        q.add(null);
        while(q.size() != 0){
            curr = q.poll();
            if(curr == null){
                d++;
            }
            else{
                if(depth == d){             //Swap nodes
                    Node temp = curr.left;
                    curr.left = curr.right;
                    curr.right = temp;
                    return;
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
    }

    static int row = 0;
    static int col = 0;
    static void traverseInorder(int arr[][], Node node){
        if(node != null){
            traverseInorder(arr, node.left);
            arr[row][col++] = node.data;
            traverseInorder(arr, node.right);
        }
    }

    static void printLevelWise(Node root)
    {
        Queue<Node> q = new LinkedList<Node>();
        Node node = null;
        q.add(root);
        q.add(node);
        Node curr = q.poll();
        while(q.size() != 0)
        {
            if(curr == null);   //do nothing
            else
            {
                if(curr.left != null)
                    q.add(curr.left);           //add its child to queue
                if(curr.right != null)
                    q.add(curr.right);
                
                if(q.peek() == null){       //if next is null print \n
                    System.out.println(curr.data);
                    q.add(null);
                }      	
                else
                    System.out.print(curr.data + " ");      
            }      
            curr = q.poll();
        }
    }

    static Node createBinaryTree(int [][] indexes){
        System.out.println("Create Binary Tree function");
        Queue<Node> q = new LinkedList<Node>();
        Node head = new Node(1);        //First element will be 1
        Node curr = head;
        int n = indexes.length;
        System.out.println(n);
        System.out.println(curr+" "+ curr.data + " " + curr.left);
        int i;
        for(i = 0; i < n; i++){
            System.out.print("\n " + curr.data  +" "+ curr + " - " + indexes[i][0] + " " + indexes[i][1]);
            if(indexes[i][0] != -1){
                curr.left = new Node(indexes[i][0]);
                System.out.println(curr.left);
                q.add(curr.left);
            }else{
                System.out.print(" Left node -1 ");
                curr.left = null;
            }
            if(indexes[i][1] != -1){
                curr.right = new Node(indexes[i][1]);
                q.add(curr.right);
            }else{
                System.out.print(" right node -1 ");
                curr.right = null;
            }
            System.out.print(" Data " + curr.data + " ");
            if(curr.left != null){
                System.out.print(" Left node" + curr.left.data +" "+ curr.left);
            }
            if(curr.right != null){
                System.out.print(" Right node" + curr.right.data +" "+ curr.right);
            }
            curr = q.poll();
        }
        System.out.println();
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
    public Node(){};
    public Node(int d){
        // System.out.println("new node is created with data " + d);
        data = d;
    }
}

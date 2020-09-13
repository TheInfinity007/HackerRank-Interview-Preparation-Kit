// Problem Link
// https://www.hackerrank.com/challenges/ctci-comparator-sorting/problem?h_l=interview&playlist_slugs%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D=sorting&h_r=next-challenge&h_v=zen

import java.util.*;

public class Solution {

    public static void main(String[] args) {
        String input = "5\namy 100\ndavid 100\nheraldo 50\naakansha 75\naleksa 150";
        Scanner scan = new Scanner(input);
        int n = scan.nextInt();

        Player[] player = new Player[n];
        Checker checker = new Checker();
        
        for(int i = 0; i < n; i++){
            player[i] = new Player(scan.next(), scan.nextInt());
        }
        scan.close();
        Arrays.sort(player, checker);
        for(int i = 0; i < player.length; i++){
            System.out.printf("%s %s\n", player[i].name, player[i].score);
        }
    }
}

class Player {
	String name;
	int score;

	Player(String name, int score) {
		this.name = name;
		this.score = score;
	}
}

class Checker implements Comparator<Player> {
  	// complete this method
	public int compare(Player a, Player b) {
        if(a.score > b.score){
            return -1;
        }
        else if(a.score < b.score){
            return 1;
        }
        else{
            String x = a.name;
            String y = b.name;
         return x.compareToIgnoreCase(y);
        }
    }
}



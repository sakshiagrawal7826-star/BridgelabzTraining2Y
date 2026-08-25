import java.util.Scanner;
public class Deck {
    static String[] initDeck(){
        String[] suits={"Hearts","Diamonds","Clubs","Spades"};
        String[] ranks={"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};
        String[] deck=new String[suits.length*ranks.length];
        int k=0;
        for(String s:suits) for(String r:ranks) deck[k++]=r+" of "+s;
        return deck;
    }
    static void shuffle(String[] deck){
        int n=deck.length;
        for(int i=0;i<n;i++){
            int r=i+(int)(Math.random()*(n-i));
            String temp=deck[i]; deck[i]=deck[r]; deck[r]=temp;
        }
    }
    static String[][] distribute(String[] deck,int n,int x){
        if(n%x!=0) return null;
        String[][] players=new String[x][n/x];
        int k=0;
        for(int i=0;i<x;i++) for(int j=0;j<n/x;j++) players[i][j]=deck[k++];
        return players;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(),x=sc.nextInt();
        String[] deck=initDeck();
        shuffle(deck);
        String[][] players=distribute(deck,n,x);
        if(players==null) System.out.println("Cannot distribute");
        else for(int i=0;i<x;i++){
            System.out.println("Player "+(i+1));
            for(String c:players[i]) System.out.println(c);
        }
    }
}

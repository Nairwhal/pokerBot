import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int numPlayers = 0;
        Scanner george = new Scanner(System.in);
        
        System.out.println("How many players total, excluding myself?");
        numPlayers = readInt(george);
        Player[] players = new Player[numPlayers];
        
        for(int i = 0; i < numPlayers; ++i) {
            System.out.println("What is the name of player " + (i + 1) + "?");
            players[i] = new Player(george.nextLine());
        }
        
        System.out.println("How many chips do I start with?");
        
        play(george, players, readInt(george));
        
        System.out.println("Thanks for letting me play!");
    }
    
    public static void play(Scanner george, Player[] players, int totalChips) {
        Card[] cards = readCards(george);
        Card[] flop = new Card[5];
        boolean stillPlaying = true;
        int[] pot = new int[1];
        int[] runningBet = new int[1];
        
        for(Player player: players) {
            player.reset();
        }
        
        stillPlaying = updateBets(george, players, flop, cards, 0, runningBet, pot, totalChips);
        
        for(int i = 0; stillPlaying && i < 3; ++i) {
            updateflop(george, flop, i);
            stillPlaying = stillPlaying && updateBets(george, players, flop, cards, 0, runningBet, pot, totalChips);
        }
        
        System.out.println("Another round? (Y/N)");
        
        if(george.next().toUpperCase().equals("Y")) {
            play(george, players, totalChips);
        }
    }
    
    public static Card[] readCards(Scanner george) {
        Card[] cards = new Card[2];
        System.out.println("What is the suit of my first card?");
        cards[0] = new Card(readInt(george));
        System.out.println("What is the value of my first card?");
        cards[0].setValue(readInt(george));
        System.out.println("What is the suit of my second card?");
        cards[1] = new Card(readInt(george));
        System.out.println("What is the value of my second card?");
        cards[1].setValue(readInt(george));
        
        return cards;
    }
    
    public static double expectedValue(int pot, int call, int raise, double[] raiseProbability, int winChance) {
        return 0d;
    }
    
    public static boolean updateBets(Scanner george, Player[] players, Card[] flop, Card[] myCards, int callBet, int[] runningBet, int[] pot, int totalChips) {
        boolean stillPlaying = false;
        
        for(Player player: players) {
            player.currentBet = 0;
            player.update(george);
            stillPlaying = stillPlaying || !player.folded;
            callBet = Math.max(callBet, player.currentBet);
            pot[0] += player.currentBet;
        }
        
        if(!stillPlaying) {
            return false;
        }
        
        /////////////////////////////////////////////////////////////////////
        /////////////////////////////////////////////////////////////////////
        /////////////////////////////////////////////////////////////////////
        /////////////////////////////////////////////////////////////////////
        //My betting logic
        int myBet = 0;
        pot[0] += myBet;
        runningBet[0] += myBet;
        
        if(myBet + runningBet[0] > callBet) {
            updateBets(george, players, flop, myCards, callBet, runningBet, pot, totalChips);
        }
        
        return true;
    }
    
    public static void updateflop(Scanner george, Card[] flop, int round) {
        if(round == 0) {
            System.out.println("What is the suit of the first card of the flop?");
            flop[0] = new Card(readInt(george));
            System.out.println("What is the value of the first card of the flop?");
            flop[0].setValue(readInt(george));
            System.out.println("What is the suit of the second card of the flop?");
            flop[1] = new Card(readInt(george));
            System.out.println("What is the value of the second card of the flop?");
            flop[1].setValue(readInt(george));
            System.out.println("What is the suit of the third card of the flop?");
            flop[2] = new Card(readInt(george));
            System.out.println("What is the value of the third card of the flop?");
            flop[2].setValue(readInt(george));
        } else if(round == 1) {
            System.out.println("What is the suit of the fourth card of the flop?");
            flop[3] = new Card(readInt(george));
            System.out.println("What is the value of the fourth card of the flop?");
            flop[3].setValue(readInt(george));
        } else {
            System.out.println("What is the suit of the fifth card of the flop?");
            flop[4] = new Card(readInt(george));
            System.out.println("What is the value of the fifth card of the flop?");
            flop[4].setValue(readInt(george));
        }
    }
    
    public static int readInt(Scanner george) {
        int out = george.nextInt();
        george.nextLine();
        return out;
    }
}
import java.util.Scanner;

public class Player {
    private String name;
    int currentBet;
    private int totalBet;
    private boolean allIn;
    boolean folded;
    
    public Player(String name) {
        this.name = name;
        currentBet = 0;
        totalBet = 0;
        allIn = false;
        folded = false;
    }
    
    public void reset() {
        currentBet = 0;
        totalBet = 0;
        allIn = false;
        folded = false;
    }
    
    public void update(Scanner george) {
        currentBet = 0;
        
        if(folded || allIn) {
            return;
        }
        
        System.out.println("Did " + name + " go all in or fold? (Y/N)");
        
        if(george.next().toUpperCase().equals("Y")) {
            System.out.println("How many chips did " + name + " bet? (0 for folding, anything else for all in)");
            currentBet = Main.readInt(george);
            
            if(currentBet == 0) {
                folded = true;
                return;
            } else {
                allIn = true;
                totalBet += currentBet;
                return;
            }
        } else {
            System.out.println("How many chips did " + name + " bet?");
            currentBet = Main.readInt(george);
            totalBet += currentBet;
            return;
        }
    }
}

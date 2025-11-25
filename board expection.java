import java.util.*;


class InvalidInputException extends Exception {
    public InvalidInputException(String msg) {
        super(msg);
    }
}


class Player {
    private String name;
    private int position;

    public Player(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int pos) {
        this.position = pos;
    }
}


class Board {
    public int checkPosition(int pos) {
        switch (pos) {
            case 4: return 14;   
            case 9: return 31;
            case 21: return 42;

            case 17: return 7;   
            case 87: return 24;
        }
        return pos;
    }
}


class Game {
    private Player p1, p2;
    private Board board;
    private Random random;

    public Game() {
        p1 = new Player("Player 1");
        p2 = new Player("Player 2");
        board = new Board();
        random = new Random();
    }

   
    public void waitForUserInput(Scanner sc) throws InvalidInputException {
        String input = sc.nextLine();
        if (!input.equals("")) {
            throw new InvalidInputException("❌ Invalid Input! Press ONLY Enter to roll the dice.");
        }
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println("🎲 SNAKES & LADDERS — OOPS + EXCEPTION HANDLING PROJECT 🎲\n");

        Player current = p1;

        while (p1.getPosition() != 100 && p2.getPosition() != 100) {

            System.out.println(current.getName() + "'s turn.");
            System.out.print("Press Enter to roll dice: ");

            try {
                waitForUserInput(sc);   
            } 
            catch (InvalidInputException e) {
                System.out.println(e.getMessage());
                System.out.println("Try again...\n");
                continue;  
            }

            
            int dice = random.nextInt(6) + 1;

            
            try {
                if (dice < 1 || dice > 6) {
                    throw new Exception("Dice generated an invalid number!");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
                continue;
            }

            System.out.println("You rolled: " + dice);

            int newPos = current.getPosition() + dice;

            if (newPos <= 100) {
                newPos = board.checkPosition(newPos);
                current.setPosition(newPos);
            } else {
                System.out.println("⚠ You must land EXACTLY on 100!");
            }

            System.out.println(current.getName() + " is now at position: " + current.getPosition() + "\n");

            
            current = (current == p1) ? p2 : p1;
        }

        if (p1.getPosition() == 100)
            System.out.println("🏆 Player 1 WINS!");
        else
            System.out.println("🏆 Player 2 WINS!");
    }
}

public class OOPSnakesAndLadders {
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}

import java.util.*;


public class SimpleSnakesLadders {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int position = 0; 

        System.out.println("SNAKES & LADDERS — Reach EXACTLY 100 to win!
");

        while (position != 100) {
            System.out.print("Press Enter to roll dice...");
            sc.nextLine();

            int dice = r.nextInt(6) + 1; 
            System.out.println("You rolled: " + dice);

            
            if (position + dice <= 100) {
                position = position + dice;  
            } else {
                System.out.println("You must land exactly on 100!");
            }

            System.out.println("You moved to: " + position);

            
            switch (position) {
                
                case 4:  System.out.println("Ladder! Go to 14"); position = 14; break;
                case 9:  System.out.println("Ladder! Go to 31"); position = 31; break;
                case 21: System.out.println("Ladder! Go to 42"); position = 42; break;

                
                case 17: System.out.println("Snake! Go to 7");  position = 7;  break;
                case 62: System.out.println("Snake! Go to 19"); position = 19; break;
                case 87: System.out.println("Snake! Go to 24"); position = 24; break;
            }

            System.out.println("Current Position: " + position + "
");
        }

        System.out.println("🎉 You reached 100 — YOU WIN!");
    }
}

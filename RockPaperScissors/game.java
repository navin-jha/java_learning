package RockPaperScissors;
import java.util.Random;
import java.util.Scanner;

public class game {
    public static void main(String[] input) {
        System.out.println("Wlcome to the Game!");
        Scanner scanner = new Scanner(System.in);
        String[] choices = { "rock", "paper", "scissors" };
        Random random = new Random();

        while (true) {
            System.out.print("Gime the value of you select(rock, paper, scissors): ");
            String userMove = scanner.nextLine().toLowerCase();
            String computerMove = choices[random.nextInt(3)];

            if (!userMove.equals("rock") && !userMove.equals("paper") && !userMove.equals("scissors")) {
                System.out.println("this is not valid moves!");
            }

            if (userMove == "exit") {
                System.out.println("Thanks form playing!");
                break;
            }
            if (userMove == computerMove) {
                System.out.println("it's a draw!");
            }

            else if ((userMove.equals("rock") && computerMove.equals("scissors")) ||
                    (userMove.equals("paper") && computerMove.equals("rock")) ||
                    (userMove.equals("scissors") && computerMove.equals("paper"))) {
                System.out.println("you win!");
            } else {
                System.out.println("you lose!");
            }

        }
        scanner.close();
    }
}
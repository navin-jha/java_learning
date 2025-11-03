package Game;
import java.util.Random;
import java.util.Scanner;

public class Game {

    static class Constructor {
        int number;
        Scanner sc = new Scanner(System.in);

        Constructor() {
            Random random = new Random();
            number = random.nextInt(100);
        }
        void playGame() {
            int userIntput;
            System.out.println("enter the gasses game!");
            do {
                System.out.print("enter the gase number!");

                userIntput = sc.nextInt();
                if (userIntput == -1) {
                    System.out.print("thanks for playing!");
                    break;
                }
                if (userIntput > number) {
                    System.out.println("you high");
                } else if (userIntput < number) {
                    System.out.println("you low");
                } else {
                    System.out.println("you win");
                }
            } while (number != userIntput);
        }
    }

    public static void main(String[] str) {
        Constructor t1 = new Constructor();
        t1.playGame();
    }
}
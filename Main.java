import java.util.Scanner;

public class Main {
    final static Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        Grid player1 = new Grid(1);
        Grid player2 = new Grid(2);

        player1.setShip();
        player2.setShip();

        while (true) {
            player2.printGrid(true);
            System.out.println("---------------------");
            player1.printGrid(false);
            System.out.println("Player 1, it's your turn:");

            player2.getShotAt();

            if (!player2.isAlive()) {
                System.out.println("You sank the last ship. You won. Congratulations!");
                break;
            }
            System.out.println("Press Enter and pass the move to another player\n...");
            SCANNER.nextLine();


            player1.printGrid(true);
            System.out.println("---------------------");
            player2.printGrid(false);
            System.out.println("Player 2, it's your turn:");

            player1.getShotAt();

            if (!player1.isAlive()) {
                System.out.println("You sank the last ship. You won. Congratulations!");
                break;
            }
            System.out.println("Press Enter and pass the move to another player\n...");
            SCANNER.nextLine();
        }
    }


}

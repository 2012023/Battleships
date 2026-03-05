import java.lang.StringBuilder;
import java.util.Scanner;

public class Grid {
    private final Scanner SCANNER = new Scanner(System.in);
    private final int gridRows = 10;
    private final int gridColumns = 10;
    private int shipCount = 0;
    private Ship[] ships = new Ship[5];
    private final Cel[][] grid;
    private final int playerNumber;

    public Grid(int playerNumber) {
        this.playerNumber = playerNumber;

        this.grid = new Cel[gridRows][gridColumns];
        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridColumns; j++) {
                grid[i][j] = new Cel();
            }
        }
    }

    public void printGrid(boolean hidden) {
        StringBuilder string = new StringBuilder();

        string.append(" ");
        for (int i = 1; i < gridRows + 1; i++) {
            string.append(String.format(" %d", i));
        }

        string.append("\n");

        for (int row = 0; row < gridRows; row++) {
            string.append(String.format("%c", (char) row + 65));

            for (int column = 0; column < gridColumns; column++) {
                string.append(String.format(" %c", getCel(row, column).getSymbol(hidden)));
            }

            string.append("\n");
        }

        System.out.println(string);
    }

    public int[][] findCellPositions(int[][] positions, int shipLength) {
        int[] start = positions[0];
        int[] end = positions[1];
        int[][] cells = new int[shipLength][2];

        if (start[0] == end[0]) {
            for (int i = 0; i < shipLength; i++) {
                cells[i][0] = start[0];
                cells[i][1] = start[1] + (start[1] > end[1] ? -1 : 1) * i;
            }
        } else {
            for (int i = 0; i < shipLength; i++) {
                cells[i][1] = start[1];
                cells[i][0] = start[0] + (start[0] > end[0] ? -1 : 1) * i;
            }
        }

        return cells;
    }

    public Cel getCel(int row, int column) {
        return grid[row][column];
    }

     public Cel[] getCelNeighbors(int row, int column) {
        Cel[] neighbors = new Cel[4];

        if (row - 1 >= 0) {
            neighbors[0] = getCel(row - 1, column);
        }
        if (row + 1 <= 9)  {
            neighbors[1] = getCel(row + 1, column);
        }
        if (column - 1 >= 0) {
            neighbors[2] = getCel(row, column - 1);
        }
        if (column + 1 <= 9) {
            neighbors[3] = getCel(row, column + 1);
        }

        return neighbors;
    }

    public int[] stringToIntegerPosition(String position) {
        int row = position.charAt(0) - 65;
        int column = Integer.parseInt(position.substring(1)) - 1;

        return new int[] {row, column};
    }

    private boolean isNotWithinLimits(int[] position) {
        return position[0] < 0 || position[0] > 9 || position[1] < 0 || position[1] > 9;
    }

    private boolean isDiagonal(int[] start, int[] end) {
        return start[0] != end[0] && start[1] != end[1];
    }

    private boolean isValidPosition(int[] start, int[] end) {
        if (isNotWithinLimits(start) || isNotWithinLimits(end) || isDiagonal(start, end)) {
            System.out.println("Error! Wrong ship location! Try again:");
            return false;
        }
        return true;
    }

    private boolean isRightLength(String name, int[] start, int[] end, int length) {
        if (Math.abs(start[1] - end[1]) + 1 == length || Math.abs(start[0] - end[0]) + 1 == length) {
            return true;
        }
        System.out.printf("Error! Wrong length of the %s (%d cells)\n", name, length);
        return false;
    }

    private boolean isOccupied(int[] start, int[] end, int length) {
        int[][] positions = new int[][] {start, end};
        int[][] cells = findCellPositions(positions, length);

        for (int i = 0; i < length; i++) {
            Cel[] neighbors = getCelNeighbors(cells[i][0], cells[i][1]);

            if (getCel(cells[i][0], cells[i][1]).isOccupied()) {
                System.out.println("Error! You placed it too close to another one. Try again:");
                return true;
            }

            for (int j = 0; j < 4; j++) {
                if (neighbors[j] != null) {
                    if (neighbors[j].isOccupied()) {
                        System.out.println("Error! You placed it too close to another one. Try again:");
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public int[][] getPosition(String name, int length) {
        int[] start;
        int[] end;

       do {
           System.out.printf("Enter the coordinates of the %s (%d cells):\n", name, length);

           String startString = SCANNER.next();
           String endString = SCANNER.next();

           start = stringToIntegerPosition(startString);
           end = stringToIntegerPosition(endString);

       } while (!isValidPosition(start, end) || !isRightLength(name, start, end, length) || isOccupied(start, end, length));

        return new int[][] {start, end};
    }

    public void setShip() {
        System.out.printf("Player %d, place your ships on the game field\n\n", playerNumber);
        printGrid(false);

        for (Battleships ship: Battleships.values()) {
            int[][] positions = getPosition(ship.name, ship.length);

            ships[shipCount] = new Ship(ship.name, ship.length, positions, this);
            shipCount++;
            printGrid(false);
        }

        System.out.println("Press Enter and pass the move to another player");
        SCANNER.nextLine();
        System.out.println("...");
        SCANNER.nextLine();

    }

    public void getShotAt() {
        int[] position = stringToIntegerPosition(SCANNER.next());

        while (isNotWithinLimits(position)) {
            System.out.println("Error! You entered invalid coordinates! Try again:");
            position = stringToIntegerPosition(SCANNER.next());
        }

        Cel cel = getCel(position[0], position[1]);

        if (cel.isOccupied()) {
            cel.damageCel();
            if (cel.getShip().isAlive()) {
                System.out.println("You hit a ship!");
            } else {
                System.out.println("You sank a ship! Specify a new target:");
            }
        } else {
            getCel(position[0], position[1]).setStatus(Status.MISSED);
            System.out.println("You missed!");
        }
    }

    public boolean isAlive() {
        for (Ship ship: ships) {
            if (ship.isAlive()) {
                return true;
            }
        }
        return false;
    }
}

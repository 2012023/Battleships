public class Ship {
    private Cel[] shipCells;
    private int shipLength;
    String name;

    public Ship(String name, int length, int[][] position, Grid grid) {
        this.name = name;
        this.shipLength = length;
        this.shipCells = getCells(grid.findCellPositions(position, shipLength), grid);
    }

    public Cel[] getCells(int[][] positions, Grid grid) {
        Cel[] cells = new Cel[shipLength];

        for (int i = 0; i < shipLength; i++) {
            cells[i] = grid.getCel(positions[i][0], positions[i][1]);
            cells[i].setShip(this);
        }

        return cells;
    }

    public void damageShip(Cel damagedCell) {
        if (isAlive()) {
            Cel[] newShipCells = new Cel[shipLength - 1];
            int newShipLength = 0;

            for (int i = 0; i < shipLength; i++) {
                if (shipCells[i] != damagedCell) {
                    newShipCells[newShipLength] = shipCells[i];
                    newShipLength++;
                }
            }

            shipCells = newShipCells;
            shipLength = newShipLength;
        }
    }

    public boolean isAlive() {
        return shipLength != 0;
    }
}

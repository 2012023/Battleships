public class Cel {
    private Ship shipOccupyingCell;
    Status status = Status.EMPTY;

    public Ship getShip() {
        return shipOccupyingCell;
    }

    public void setShip(Ship ship) {
        shipOccupyingCell = ship;
        status = Status.OCCUPIED;
    }

    public char getSymbol(boolean hidden) {
        return status.getSymbol(hidden);
    }

    public void setStatus(Status status) { this.status = status; }

    public boolean isOccupied() { return status == Status.OCCUPIED || status == Status.MISSED; }

    public void damageCel() {
        if (isOccupied()) {
            status = Status.HIT;
            shipOccupyingCell.damageShip(this);
        }
    }
}

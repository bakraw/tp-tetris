package fr.univ_rouen.leeea.tetris.model.geometries;

import fr.univ_rouen.leeea.tetris.model.transform.Movable;

public class Block implements Movable {

    private int column, row;

    public Block(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    @Override
    public void move(int dr, int dc) {
        row += dr;
        column += dc;
    }

    public void rotate(Block center) {
        int dr = this.row - center.row;
        int dc = this.column - center.column;
        this.row = center.row - dc;
        this.column = center.column + dr;
    }

}

package fr.univ_rouen.leeea.tetris.model;

import fr.univ_rouen.leeea.tetris.model.geometries.Block;
import fr.univ_rouen.leeea.tetris.model.geometries.Line;
import fr.univ_rouen.leeea.tetris.model.geometries.Tetromino;
import javafx.scene.paint.Color;

import java.util.Arrays;

public class LinesManager {
    private final int nbLines;
    private final int nbColumns;
    private Line[] lines;

    public LinesManager(int nbLines, int nbColumns) {
        this.nbLines = nbLines;
        this.nbColumns = nbColumns;
        this.lines = new Line[nbLines];
        for (int i = 0; i < nbLines; i++) {
            this.lines[i] = new Line(nbColumns);
        }
        System.out.println(lines);
    }

    public Boolean intersects(Tetromino tetromino) {
        for (int i = 0; i < 4; i++) {
            Block block = tetromino.getBlock(i);

            if (block.getRow() < this.nbLines) {
                if (this.getColor(block.getRow(), block.getColumn()) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public void clearFullLines() {
        for (int i = 0; i < nbLines; i++) {
            if (this.getLine(i).isFull()) {
                for (int j = 0; j < this.nbColumns; j++) {
                    this.setColor(i, j, null);
                }
                for (int j = i; j < nbLines-1; j++) {
                    this.lines[j] = this.lines[j+1];
                }
            }
        }
    }

    public Line getLine(int row) {
        return lines[row];
    }

    public Color getColor(int row, int column){
        return lines[row].getColor(column);
    }

    public void setColor(int row, int column, Color color){
        lines[row].setColor(column, color);
    }
}

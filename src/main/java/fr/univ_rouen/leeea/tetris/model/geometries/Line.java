package fr.univ_rouen.leeea.tetris.model.geometries;

import javafx.scene.paint.Color;

public class Line {

    private final Color[] colors;
    private final int nbColumns;

    public Line(int nbColumns) {
        this.colors = new Color[nbColumns];
        this.nbColumns = nbColumns;
    }

    public Boolean isFull(){
        for (int i = 0; i < nbColumns; i++) {
            if (this.colors[i] == null) {
                return false;
            }
        }
        return true;
    }

    public Color getColor(int column) {
        return this.colors[column];
    }

    public void setColor(int column, Color color) {
        this.colors[column] = color;
    }
}

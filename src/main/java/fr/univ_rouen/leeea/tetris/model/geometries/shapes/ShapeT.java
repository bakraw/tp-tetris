package fr.univ_rouen.leeea.tetris.model.geometries.shapes;

import fr.univ_rouen.leeea.tetris.model.geometries.Block;
import fr.univ_rouen.leeea.tetris.model.geometries.Tetromino;
import javafx.scene.paint.Color;

import java.awt.*;

public class ShapeT extends Tetromino {
    public ShapeT(){
        super(
                new Block(0, 1),
                new Block(1, 0),
                new Block(1, 1),
                new Block(1, 2),
                Color.MAGENTA
        );
    }

    public Block getCenter() {
        return this.getBlock(2);
    }
}

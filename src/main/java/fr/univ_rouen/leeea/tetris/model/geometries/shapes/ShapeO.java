package fr.univ_rouen.leeea.tetris.model.geometries.shapes;

import fr.univ_rouen.leeea.tetris.model.geometries.Block;
import fr.univ_rouen.leeea.tetris.model.geometries.Tetromino;
import javafx.scene.paint.Color;

public class ShapeO extends Tetromino {
    public ShapeO(){
        super(
                new Block(0, 0),
                new Block(0, 1),
                new Block(1, 0),
                new Block(1, 1),
                Color.YELLOW
        );
    }

    public Block getCenter(){
        return null;
    }
}

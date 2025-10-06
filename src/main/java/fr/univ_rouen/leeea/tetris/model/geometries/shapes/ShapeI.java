package fr.univ_rouen.leeea.tetris.model.geometries.shapes;

import fr.univ_rouen.leeea.tetris.model.geometries.Block;
import fr.univ_rouen.leeea.tetris.model.geometries.Tetromino;
import javafx.scene.paint.Color;

public class ShapeI extends Tetromino {
    public ShapeI() {
        super(
                new Block(0, 0),
                new Block(1, 0),
                new Block(2, 0),
                new Block(3, 0),
                Color.CYAN
        );
    }

    public Block getCenter(){
        return this.getBlock(2);
    }
}

package fr.univ_rouen.leeea.tetris.model.geometries.shapes;

import fr.univ_rouen.leeea.tetris.model.TetrisModel;
import fr.univ_rouen.leeea.tetris.model.geometries.Block;
import fr.univ_rouen.leeea.tetris.model.geometries.Tetromino;
import javafx.scene.paint.Color;

public class ShapeSZ extends Tetromino {
    public ShapeSZ(Boolean S) {
        super(
                new Block(S?0:1, 0),
                new Block(0, 1),
                new Block(1, 1),
                new Block(S?1:0, 2),
                S?Color.LIMEGREEN:Color.RED
        );
    }

    public Block getCenter(){
        return this.getBlock(2);
    }
}

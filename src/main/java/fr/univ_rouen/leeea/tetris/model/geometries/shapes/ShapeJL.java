package fr.univ_rouen.leeea.tetris.model.geometries.shapes;

import fr.univ_rouen.leeea.tetris.model.geometries.Block;
import fr.univ_rouen.leeea.tetris.model.geometries.Tetromino;
import javafx.scene.paint.Color;

public class ShapeJL extends Tetromino {
    public ShapeJL(Boolean J){
        super(
                new Block(0, J?0:1),
                new Block(0, J?1:0),
                new Block(1, J?1:0),
                new Block(2, J?1:0),
                J?Color.BLUE:Color.ORANGE
        );
    }

    public Block getCenter(){
        return this.getBlock(2);
    }
}

package fr.univ_rouen.leeea.tetris.model.geometries;

import fr.univ_rouen.leeea.tetris.model.transform.Movable;
import fr.univ_rouen.leeea.tetris.model.transform.Rotatable;
import javafx.scene.paint.Color;

public abstract class Tetromino implements Movable, Rotatable {

    static final public int NB_BLOCKS = 4;

    private Block[] blocks;
    private Color color;

    protected Tetromino(Block block0, Block block1, Block block2, Block block3, Color color) {
        blocks = new Block[NB_BLOCKS];
        blocks[0] = block0;
        blocks[1] = block1;
        blocks[2] = block2;
        blocks[3] = block3;
        this.color = color;
    }

    @Override
    public void move(int dr, int dc) {
        for (int i=0; i < 4; i++){
            this.blocks[i].move(dr, dc);
        }
    }

    protected abstract Block getCenter();

    public void rotate() {
        Block center = getCenter();
        for (int i=0; i < 4; i++){
            blocks[i].rotate(center);
        }
    }

    public Block getBlock(int index) {
        return blocks[index];
    }

    public Color getColor() {
        return color;
    }

    public Boolean isTooFarLeft() {
        for (int i=0; i < 4; i++){
            if (blocks[i].getColumn() < 0) {
                return true;
            }
        }
        return false;
    }

    public Boolean isTooFarRight(int nbColumns) {
        for (int i=0; i < 4; i++){
            if (blocks[i].getColumn() == nbColumns) {
                return true;
            }
        }
        return false;
    }

    public Boolean isTooFarDown() {
        for (int i=0; i < 4; i++){
            if (blocks[i].getRow() < 0) {
                return true;
            }
        }
        return false;
    }

}

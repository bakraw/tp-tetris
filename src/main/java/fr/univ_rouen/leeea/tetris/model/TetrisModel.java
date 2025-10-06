package fr.univ_rouen.leeea.tetris.model;

import fr.univ_rouen.leeea.tetris.model.geometries.Block;
import fr.univ_rouen.leeea.tetris.model.geometries.shapes.*;

import java.util.Random;

import fr.univ_rouen.leeea.tetris.model.geometries.Tetromino;
import fr.univ_rouen.leeea.tetris.view.TetrisCanvas;

public class TetrisModel {

    private TetrisCanvas canvas;
    private final int nbLines;
    private final int nbColumns;
    private Tetromino fallingTetromino;
    private LinesManager linesManager;
    public TetrisModel(int nbLines, int nbColumns, LinesManager linesManager) {
        this.nbLines = nbLines;
        this.nbColumns = nbColumns;
        this.linesManager = linesManager;
    }

    public void setCanvas(TetrisCanvas canvas) {
        this.canvas = canvas;
        updateCanvas();
    }

    public void moveLeft() {
        fallingTetromino.move(0, -1);
        if (fallingTetromino.isTooFarLeft()
                || linesManager.intersects(fallingTetromino)){
            moveRight();
        }
        updateCanvas();
    }

    public void moveRight() {
        // move falling tetromino
        fallingTetromino.move(0, 1);
        if (fallingTetromino.isTooFarRight(nbColumns)
                || linesManager.intersects(fallingTetromino)){
            moveLeft();
        }
        // canvas needs to update
        updateCanvas();
    }

    public void rotate() {
        fallingTetromino.rotate();
        if (fallingTetromino.isTooFarLeft()
                || fallingTetromino.isTooFarRight(nbColumns)
                || fallingTetromino.isTooFarDown()
                || linesManager.intersects(fallingTetromino)) {
            for (int i = 0; i < 3; i++) {
                fallingTetromino.rotate();
            }
        }
        updateCanvas();
    }

    public void moveDown() {
        fallingTetromino.move(-1, 0);
        if (fallingTetromino.isTooFarDown() || linesManager.intersects(fallingTetromino)){
            fallingTetromino.move(1, 0);
            for (int i = 0; i < 4; i++) {
                Block block = fallingTetromino.getBlock(i);
                linesManager.setColor(block.getRow(), block.getColumn(), fallingTetromino.getColor());
            }
            initFallingTetromino();
        }
        updateCanvas();
    }

    private void updateCanvas() {
        linesManager.clearFullLines();
        if (canvas != null) {
            canvas.update(fallingTetromino);
        }
    }

    public void initFallingTetromino() {
        Random rng = new Random();
        int randomTetromino = rng.nextInt(7);
        switch(randomTetromino) {
            case 0:
                fallingTetromino = new ShapeI();
                break;
            case 1:
                fallingTetromino = new ShapeO();
                break;
            case 2:
                fallingTetromino = new ShapeT();
                break;
            case 3:
                fallingTetromino = new ShapeS();
                break;
            case 4:
                fallingTetromino = new ShapeZ();
                break;
            case 5:
                fallingTetromino = new ShapeJ();
                break;
            case 6:
                fallingTetromino = new ShapeL();
                break;
        }

        fallingTetromino.move(this.nbLines, (this.nbColumns/2)-1);

        updateCanvas();
    }
}

package fr.univ_rouen.leeea.tetris.view;

import fr.univ_rouen.leeea.tetris.model.LinesManager;
import fr.univ_rouen.leeea.tetris.model.geometries.Block;
import fr.univ_rouen.leeea.tetris.model.geometries.Tetromino;
import fr.univ_rouen.leeea.tetris.model.geometries.Line;
import fr.univ_rouen.leeea.tetris.model.TetrisModel;
import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;

public class TetrisCanvas extends Canvas {

    private static final double STROKE_PERCENTAGE = 0.07;
    private final int nbLines;
    private final int nbColumns;
    private final double blockSize;
    private final LinesManager linesManager;

    public TetrisCanvas(int nbLines, int nbColumns, double blockSize, LinesManager linesManager) {
        super(nbColumns * blockSize, nbLines * blockSize);
        this.nbColumns = nbColumns;
        this.nbLines = nbLines;
        this.blockSize = blockSize;
        this.linesManager = linesManager;
        getGraphicsContext2D().setLineWidth(blockSize * STROKE_PERCENTAGE);
    }

    public void update(Tetromino tetromino) {
        getGraphicsContext2D().clearRect(0, 0, getWidth(), getHeight());
        if (tetromino != null) {
            for (int j = 0; j < Tetromino.NB_BLOCKS; j++) {
                Block block = tetromino.getBlock(j);
                drawBlock(block, tetromino.getColor(), Color.GRAY);
            }
        }

        for (int i = 0; i < this.nbLines; i++) {
            drawLine(i, this.linesManager.getLine(i));
        }
    }

    private void drawBlock(Block block, Color fillColor, Color strokeColor) {
        double cornerX = block.getColumn() * blockSize;
        double[] xCoord = new double[]{
                cornerX,
                cornerX + blockSize,
                cornerX + blockSize,
                cornerX
        };
        double cornerY = (nbLines - block.getRow()) * blockSize;
        double[] yCoord = new double[]{
                cornerY,
                cornerY,
                cornerY - blockSize,
                cornerY - blockSize
        };
        getGraphicsContext2D().setFill(fillColor);
        getGraphicsContext2D().fillPolygon(xCoord, yCoord, 4);
        getGraphicsContext2D().setStroke(strokeColor);
        getGraphicsContext2D().strokePolygon(xCoord, yCoord, 4);
    }

    private void drawBlock(int row, int column, Color fillColor, Color strokeColor) {
        double cornerX = column * blockSize;
        double[] xCoord = new double[]{
                cornerX,
                cornerX + blockSize,
                cornerX + blockSize,
                cornerX
        };
        double cornerY = (nbLines - row) * blockSize;
        double[] yCoord = new double[]{
                cornerY,
                cornerY,
                cornerY - blockSize,
                cornerY - blockSize
        };
        getGraphicsContext2D().setFill(fillColor);
        getGraphicsContext2D().fillPolygon(xCoord, yCoord, 4);
        getGraphicsContext2D().setStroke(strokeColor);
        getGraphicsContext2D().strokePolygon(xCoord, yCoord, 4);
    }

    private void drawLine(int row, Line line) {
        for (int column = 0; column < this.nbColumns; column++) {
            if (line.getColor(column) != null) {
                drawBlock(row, column, line.getColor(column), Color.GREY);
            }
        }
    }
}

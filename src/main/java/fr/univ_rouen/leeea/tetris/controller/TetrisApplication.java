package fr.univ_rouen.leeea.tetris.controller;

import fr.univ_rouen.leeea.tetris.model.LinesManager;
import fr.univ_rouen.leeea.tetris.model.TetrisModel;
import fr.univ_rouen.leeea.tetris.view.TetrisCanvas;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TetrisApplication extends Application {

    private static final int NB_LINES = 20;
    private static final int NB_COLUMNS = 10;
    private static final double BLOCK_SIZE = 30.0;

    private TetrisModel model;
    private final LinesManager linesManager = new LinesManager(NB_LINES, NB_COLUMNS);

    @Override
    public void start(Stage stage) {
        stage.setTitle("Tetris");

        model = new TetrisModel(NB_LINES, NB_COLUMNS, linesManager);
        model.initFallingTetromino();

        Group root = new Group();
        TetrisCanvas canvas = new TetrisCanvas(NB_LINES, NB_COLUMNS, BLOCK_SIZE, linesManager);
        model.setCanvas(canvas);

        canvas.setFocusTraversable(true);
        canvas.setOnKeyPressed(keyEvent ->
                {
                    switch (keyEvent.getCode()) {
                        case LEFT:
                            model.moveLeft();
                            break;
                        case RIGHT:
                            model.moveRight();
                            break;
                        case UP:
                            model.rotate();
                            break;
                        case DOWN:
                            model.moveDown();
                            break;
                    }
                }
        );

        root.getChildren().add(canvas);
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
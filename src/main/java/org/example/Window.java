package org.example;

import sk.upjs.jpaz2.*;

import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Window extends JPAZWindow {


    //pane for loading
    static class Loading extends DefaultPane {


        //loading image as background
        @Override
        protected ImageShape setBackgroundShape() {
            return LOADING_SHAPE;
        }
    }


    //pane for win
    static class WinningPane extends DefaultPane {


        private boolean hasCompleted;                                                                                   //boolean to return to menu


        //WinningPane constructor
        public WinningPane() {
            super();
            Sound.loop("final");                                                                              //playing final music
        }


        //setting next level as plot
        public void setToPlot() {
            this.hasCompleted = true;


            try (PrintWriter pw = new PrintWriter(LEVELS_FILE)) {
                pw.println(0);
            } catch (FileNotFoundException e) {
                throw new RuntimeException("Failed to write level", e);
            }
        }


        //getter of return to menu
        public boolean isCompleted() {
            return hasCompleted;
        }


        //setting background
        @Override
        protected ImageShape setBackgroundShape() {
            return WIN_SHAPE;
        }


        //going to menu
        @Override
        protected void onMouseClicked(int x, int y, MouseEvent detail) {
            if (detail.getButton() == MouseEvent.BUTTON1) {
                this.setToPlot();
            }
        }


        //going to menu (for better experience)
        @Override
        protected void onMouseDragged(int x, int y, MouseEvent detail) {
            if (detail.getButton() == MouseEvent.BUTTON1) {
                this.setToPlot();
            }
        }
    }


    private static final ImageShape WIN_SHAPE = new ImageShape(org.example.Window.class.getResource("/win.png")); //image of win
    private static final ImageShape LOADING_SHAPE = new ImageShape(Window.class.getResource("/loading.png"));     //image of loading
    private static final ImageShape ICON_SHAPE = new ImageShape(Window.class.getResource("/icon.png"));           //image of icon
    private static final String LEVELS_FILE = "Levels.txt";                                                             //file to write data
    private static final int GAME_LOOP_DELAY_MS = 200;                                                                  //delay for game loop
    private static final int LOADING_DELAY_MS = 150;                                                                    //delay for loading
    private static final int WINDOW_WIDTH = LOADING_SHAPE.getWidth();                                                   //window width
    private static final int WINDOW_HEIGHT = LOADING_SHAPE.getHeight();                                                 //window height
    private boolean gameLoop = true;                                                                                    //game loop running boolean
    private int levelNumber;                                                                                            //number of level


    //Window constructor
    public Window(MenuPane menu) {
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.center();
        this.bindTo(menu);
        this.setResizable(false);
        this.setIconImage(ICON_SHAPE);
        this.setTitle("Menu");
        this.gameLoop();
    }


    //writing level number to file
    private static void writeLevelToFile(int level) {
        try (PrintWriter pw = new PrintWriter(LEVELS_FILE)) {
            pw.println(level);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Failed to write level", e);
        }
    }


    //check if levels file exist
    private void isLevelsFileExists() {
        File file = new File(LEVELS_FILE);
        if (!file.exists()) {
            Window.writeLevelToFile(-1);                                                                                //writing -1 to return to menu
        }
    }


    //read level number from file
    private void readLevelFromFile() {
        isLevelsFileExists();


        try (Scanner sc = new Scanner(new File(LEVELS_FILE))) {
            if (sc.hasNextInt()) {                                                                                      //if byte input
                levelNumber = sc.nextInt();
                if (levelNumber < 0 || levelNumber > 6) {                                                               //if wrong number input
                    levelNumber = -1;
                }
            } else {                                                                                                    //if wrong input
                levelNumber = -1;
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Failed to read level", e);
        }
    }


    //changing level
    private void changeLevel() {
        if (this.getPane() instanceof GamePane) {
            GamePane gamePane = (GamePane) this.getPane();
            if (gamePane.isLevelCompleted()) {
                Window.writeLevelToFile(levelNumber + 1);
            }
        }


        this.bindTo(new Loading());                                                                                     //loading
        readLevelFromFile();                                                                                            //setting levelNumber
        DefaultPane level = createPaneForLevel(levelNumber);                                                            //making level
        JPAZUtilities.delay(LOADING_DELAY_MS);                                                                          //delay for longer loading
        this.bindTo(level);                                                                                             //moving to level
        setTitle(level);                                                                                                //setting title


        if (level instanceof PlotPane) {                                                                                //moving text for PlotPane
            ((PlotPane) level).movingText();
        }
    }


    //creating level from number in LEVELS_FILE
    private DefaultPane createPaneForLevel(int level) {


        //stopping music of levels
        if (level >= 1 && level <= 6) {
            for (int i = 1; i <= 5; i++) {
                Sound.clearMem("level_" + i);
            }
        }


        switch (level) {
            case 0:
                Window.writeLevelToFile(1);
                return new PlotPane();
            case 1:
                return new Level_1();
            case 2:
                return new Level_2();
            case 3:
                return new Level_3();
            case 4:
                return new Level_4();
            case 5:
                return new Level_5();
            case 6:
                return new WinningPane();
            default:
                Window.writeLevelToFile(0);
                return new MenuPane();
        }
    }


    //setting title for levels
    private void setTitle(DefaultPane pane) {
        if (pane instanceof PlotPane) {
            this.setTitle("Plot");
        } else if (pane instanceof MenuPane) {
            this.setTitle("Menu");
        } else if (pane instanceof WinningPane) {
            this.setTitle("Win");
        } else {
            this.setTitle("Level " + levelNumber);
        }
    }


    //check for changing level
    private boolean shouldChangeLevel() {
        Pane currentPane = this.getPane();


        if (currentPane instanceof MenuPane) {                                                                          //check for menu
            return ((MenuPane) currentPane).isPlayPressed();
        }
        if (currentPane instanceof PlotPane) {                                                                          //check for plot
            return ((PlotPane) currentPane).isGoToLevel();
        }
        if (currentPane instanceof GamePane) {                                                                          //check for levels
            GamePane gamePane = (GamePane) currentPane;
            return gamePane.isLevelCompleted() || gamePane.isRestartLevel();
        }
        if (currentPane instanceof WinningPane && ((WinningPane) currentPane).isCompleted()) {                          //check for winning
            this.endLoop();
        }


        return false;
    }


    //ending game loop
    public void endLoop() {
        gameLoop = false;
    }


    //game loop
    private void gameLoop() {
        while (gameLoop) {
            if (shouldChangeLevel()) {
                changeLevel();
            }
            JPAZUtilities.delay(GAME_LOOP_DELAY_MS);
        }
        System.exit(0);
    }


    //main method to start
    public static void main(String[] args) {
        File file = new File(LEVELS_FILE);
        if (!file.exists()) {
            Window.writeLevelToFile(0);                                                                                 //writing 0 to move to plot
        }


        new Window(new MenuPane());                                                                                     //making window
    }
}

package org.example;

import sk.upjs.jpaz2.*;

import java.awt.event.KeyEvent;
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


        private static final String MUSIC = "final";                                                                    //name of final music
        private boolean hasCompleted;                                                                                   //boolean to return to menu


        //getter of return to menu
        public boolean isCompleted() {
            return this.hasCompleted;
        }


        //setting background
        @Override
        protected ImageShape setBackgroundShape() {
            return WIN_SHAPE;
        }


        //setting music
        @Override
        protected String setMusic() {
            return MUSIC;
        }


        //ending game
        @Override
        protected void onMouseClicked(int x, int y, MouseEvent detail) {
            if (detail.getButton() == MouseEvent.BUTTON1) {
                this.hasCompleted = true;
            }
        }


        //ending game
        @Override
        protected void onMouseDragged(int x, int y, MouseEvent detail) {
            this.hasCompleted = true;
        }


        //ending game
        @Override
        protected void onKeyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {                                                                  //if pressed on spase
                this.hasCompleted = true;
            }
        }
    }


    private static final ImageShape WIN_SHAPE = new ImageShape(org.example.Window.class.getResource("/win.png")); //image of win
    private static final ImageShape LOADING_SHAPE = new ImageShape(Window.class.getResource("/loading.png"));     //image of loading
    private static final ImageShape ICON_SHAPE = new ImageShape(Window.class.getResource("/icon.png"));           //image of icon
    private static final String LEVELS_FILE = "Levels.txt";                                                             //file to write data
    private static final int WINDOW_WIDTH = LOADING_SHAPE.getWidth();                                                   //window width
    private static final int WINDOW_HEIGHT = LOADING_SHAPE.getHeight();                                                 //window height
    private static final int GAME_LOOP_DELAY_MS = 200;                                                                  //delay for game loop
    private static final int LOADING_DELAY_MS = 150;                                                                    //delay for loading
    private static int levelNumber;                                                                                     //number of level
    private boolean gameLoop = true;                                                                                    //game loop running boolean


    //Window constructor
    public Window(MenuPane menu) {
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);                                                                      //setting window sizes
        this.center();                                                                                                  //centring window
        this.setResizable(false);                                                                                       //setting window unresizable
        this.setIconImage(ICON_SHAPE);                                                                                  //setting icon image
        this.setTitle("Menu");                                                                                          //setting title for menu
        this.bindTo(menu);                                                                                              //binding to menu
        this.gameLoop();                                                                                                //starting gameLoop
    }


    //writing levelNumber to file
    private static void writeLevelToFile(int level) {
        try (PrintWriter pw = new PrintWriter(LEVELS_FILE)) {
            pw.println(level);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Failed to write level", e);
        }
    }


    //check if levels file exist
    private static void isLevelsFileExists() {
        File file = new File(LEVELS_FILE);                                                                              //creating file to write levels
        if (!file.exists()) {                                                                                           //if file didn't exist
            levelNumber = -1;                                                                                           //setting levelNumber to -1
            Window.writeLevelToFile(levelNumber);                                                                       //writing -1 to return to menu
        }
    }


    //read levelNumber from file
    private static void readLevelFromFile() {
        Window.isLevelsFileExists();                                                                                    //check if level file exist


        if (levelNumber == -1)
            return;                                                                                                     //check if file don`t existed we don`t need to read file


        try (Scanner sc = new Scanner(new File(LEVELS_FILE))) {
            if (sc.hasNextInt()) {
                levelNumber = sc.nextInt();                                                                             //scanning levelNumber from level file
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Failed to read level", e);
        }
    }


    //changing level
    private void changeLevel() {
        if (this.getPane() instanceof GamePane && ((GamePane) this.getPane()).isLevelCompleted() ||                     //if current pane is GamePane and level is completed
                this.getPane() instanceof PlotPane)                                                                     //or if current pane is PlotPane
            Window.writeLevelToFile(levelNumber + 1);                                                                   //writing next level number


        this.bindTo(new Loading());                                                                                     //loading
        Window.readLevelFromFile();                                                                                     //setting levelNumber
        DefaultPane level = Window.createPaneForLevel(levelNumber);                                                     //making level
        JPAZUtilities.delay(LOADING_DELAY_MS);                                                                          //delay for longer loading
        this.bindTo(level);                                                                                             //moving to level
        setTitle(level);                                                                                                //setting title
    }


    //creating level from number in LEVELS_FILE
    private static DefaultPane createPaneForLevel(int level) {


        //stopping level music
        if (level >= 1 && level <= 6) {
            for (int i = 1; i <= 5; i++) {
                Sound.clearMem("level_" + i);
            }
        }


        switch (level) {
            case 0:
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
                Window.writeLevelToFile(0);
                return new WinningPane();
            default:
                Window.writeLevelToFile(0);
                return new MenuPane();
        }
    }


    //setting title for levels
    private void setTitle(DefaultPane pane) {
        if (pane instanceof PlotPane) {                                                                                 //title for plot
            this.setTitle("Plot");
        } else if (pane instanceof MenuPane) {                                                                          //title for menu
            this.setTitle("Menu");
        } else if (pane instanceof WinningPane) {                                                                       //title for final
            this.setTitle("Win");
        } else {                                                                                                        //titles for levels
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


    //game loop
    private void gameLoop() {
        while (this.gameLoop) {
            if (this.shouldChangeLevel()) {                                                                             //check if we should change level
                this.changeLevel();                                                                                     //change level
            }
            JPAZUtilities.delay(GAME_LOOP_DELAY_MS);                                                                    //delay for check to change level
        }
        System.exit(0);                                                                                           //closing game
    }


    //ending game loop
    public void endLoop() {
        this.gameLoop = false;
    }


    //main method to start
    public static void main(String[] args) {
        File file = new File(LEVELS_FILE);                                                                              //creating file to write levels
        if (!file.exists()) {                                                                                           //if file didn't exist
            Window.writeLevelToFile(0);                                                                                 //writing 0 to move to plot
        }


        new Window(new MenuPane());                                                                                     //making window
    }
}

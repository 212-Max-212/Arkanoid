package org.example;

import sk.upjs.jpaz2.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Window extends JPAZWindow {


    //pane for loading
    static class Loading extends DefaultPane {


        //loading image on background
        @Override
        protected ImageShape getBackgroundShape() {
            return LOADING_IMAGE;
        }
    }


    private static final ImageShape LOADING_IMAGE = new ImageShape(Window.class.getResource("/loading.png"));     //image of loading
    private static final ImageShape ICON = new ImageShape(Window.class.getResource("/icon.png"));                 //image of icon
    private static final int WINDOW_WIDTH = 640;                                                                        //window width
    private static final int WINDOW_HEIGHT = 672;                                                                       //window height
    private int levelNumber;                                                                                            //number of level


    //Window constructor
    public Window(MenuPane menu) {
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);                                                                      //setting size of window
        this.center();                                                                                                  //centring level
        this.bindTo(menu);                                                                                              //setting menu
        this.setResizable(false);                                                                                       //setting window unresizable
        this.setIconImage(ICON);                                                                                        //setting icon of window
        this.setTitle("Menu");                                                                                          //setting title for menu
        this.gameLoop();                                                                                                //gameLoop
    }


    //reading file to get level number
    public void getNextLevelNumber() {
        try (Scanner sc = new Scanner(new File("Levels.txt"))) {
            if (sc.hasNextInt()) {                                                                                      //if int input
                levelNumber = sc.nextInt();
                if (levelNumber < 0 || levelNumber > 4) {                                                               //if wrong number input
                    levelNumber = 0;
                }
            } else {                                                                                                    //if wrong input
                levelNumber = 0;
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException();
        }
    }


    //change level
    public void changeLevel() {
        this.getNextLevelNumber();                                                                                      //get number of next level
        this.bindTo(new Loading());                                                                                     //setting loading
        DefaultPane level = this.makePane(levelNumber);                                                                 //setting level
        JPAZUtilities.delay(150);                                                                                  //delay to longer loading on screen
        this.bindTo(level);                                                                                             //setting Level
        if (level instanceof PlotPane) {
            this.setTitle("Plot");                                                                                      //setting title for plot
            ((PlotPane) level).movingText();
        } else {
            this.setTitle("Level " + levelNumber);                                                                      //setting title for level
        }
    }


    //setting pane
    private DefaultPane makePane(int level) {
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
            default:
                return new MenuPane();
        }
    }


    //gameLoop
    public void gameLoop() {
        while (levelNumber >= 0) {
            if ((this.getPane() instanceof MenuPane && (((MenuPane) this.getPane()).isPlayPressed())) ||                //check for menu
                    (this.getPane() instanceof PlotPane && ((PlotPane) this.getPane()).isGoToLevel()) ||                //check for plot
                    (this.getPane() instanceof GamePane && (((GamePane) this.getPane()).isLevelCompleted() ||           //check for levels
                            ((GamePane) this.getPane()).isRestartLevel()))) {
                changeLevel();                                                                                          //changing level
            }
            JPAZUtilities.delay(50);
        }
    }
}

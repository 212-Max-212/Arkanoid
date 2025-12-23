package org.example;

import sk.upjs.jpaz2.*;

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


    private static final ImageShape LOADING_SHAPE = new ImageShape(Window.class.getResource("/loading.png"));     //image of loading
    private static final ImageShape ICON_SHAPE = new ImageShape(Window.class.getResource("/icon.png"));           //image of icon
    private static final int WINDOW_WIDTH = LOADING_SHAPE.getWidth();                                                   //window width
    private static final int WINDOW_HEIGHT = LOADING_SHAPE.getHeight();                                                 //window height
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


    //reading file to get level number
    public void getNextLevelNumber() {


        //correcting possible file problems
        File file = new File("Levels.txt");
        if (!file.exists()) {
            try (PrintWriter pw = new PrintWriter(file)) {
                pw.println(-1);
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }


        try (Scanner sc = new Scanner(new File("Levels.txt"))) {
            if (sc.hasNextInt()) {                                                                                      //if int input
                levelNumber = sc.nextInt();
                if (levelNumber < 0 || levelNumber > 5) {                                                               //if wrong number input
                    levelNumber = -1;
                }
            } else {                                                                                                    //if wrong input
                levelNumber = -1;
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
        } else if (level instanceof MenuPane) {                                                                         //setting title for menu
            this.setTitle("Menu");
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
            case 5:
                return new Level_5();
            default:


                //for possible problems with file
                try (PrintWriter pw = new PrintWriter("Levels.txt")) {
                    pw.flush();
                    pw.println(0);
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }


                return new MenuPane();
        }
    }


    //gameLoop
    public void gameLoop() {
        while (true) {
            if ((this.getPane() instanceof MenuPane && (((MenuPane) this.getPane()).isPlayPressed())) ||                //check for menu
                    (this.getPane() instanceof PlotPane && ((PlotPane) this.getPane()).isGoToLevel()) ||                //check for plot
                    (this.getPane() instanceof GamePane && (((GamePane) this.getPane()).isLevelCompleted() ||           //check for levels
                            ((GamePane) this.getPane()).isRestartLevel()))) {
                changeLevel();                                                                                          //changing level
            }
            JPAZUtilities.delay(200);                                                                              //delay to less often check
        }
    }
}

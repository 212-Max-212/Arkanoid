package org.example;

import sk.upjs.jpaz2.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Window extends JPAZWindow {


    private static final ImageShape LOADING_IMAGE = new ImageShape(Window.class.getResource("/loading.png"));     //loading image
    private int levelNumber;                                                                                            //number of level
    private Turtle loading;


    //Window constructor
    public Window(MenuPane menu) {
        this.setSize(640, 672);                                                                             //setting size of window
        this.center();                                                                                                  //centring level
        this.bindTo(menu);                                                                                              //setting menu
        this.setIconImage(new ImageShape("/icon.png"));                                                     //setting icon of window
        this.setResizable(false);                                                                                       //setting window unresizable
        this.setTitle("Menu");                                                                                          //setting title for menu
        this.loading = new Turtle();                                                                                    //making turtle for loadings
        loading.setShape(LOADING_IMAGE);                                                                                //drawing loading image
        this.gameLoop();                                                                                                //gameLoop
    }


    //change level
    public void changeLevel() {
        DefaultPane level;                                                                                              //pane to change


        //reading file to get level number
        try (Scanner sc = new Scanner(new File("Levels.txt"))) {
            if (sc.hasNextInt()) {                                                                                      //if normal input
                levelNumber = sc.nextInt();
            } else {                                                                                                    //if wrong input
                levelNumber = 0;
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException();
        }


        this.getPane().add(loading);                                                                                    //adding loading to this pane


        //switching levels
        switch (levelNumber) {
            case 0:
                level = new PlotPane();                                                                                 //initialize level as PlotPane
                JPAZUtilities.delay(150);                                                                          //delay to longer loading on screen
                this.setTitle("Plot");                                                                                  //setting title
                this.getPane().clear();                                                                                 //clear last pane
                this.bindTo(level);                                                                                     //setting PlotPane
                ((PlotPane) level).movingText();                                                                        //moving plot text
                return;                                                                                                 //ending method
            case 1:
                level = new Level_1();                                                                                  //initialize level as level
                break;                                                                                                  //break switch
            case 2:
                level = new Level_2();
                break;
            case 3:
                level = new Level_3();
                break;
            case 4:
                level = new Level_4();
                break;
            default:                                                                                                    //for wrong input
                level = new MenuPane();                                                                                 //initialize level as MenuPane
                JPAZUtilities.delay(150);                                                                          //delay to longer loading on screen
                this.setTitle("Menu");                                                                                  //setting title
                this.getPane().clear();                                                                                 //clear last pane
                this.bindTo(level);                                                                                     //setting MenuPane


                //rewrite for normal input
                try (PrintWriter pw = new PrintWriter("Levels.txt")) {
                    pw.flush();
                    pw.println(0);
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
                return;
        }


        JPAZUtilities.delay(150);                                                                                  //delay to longer loading on screen
        this.setTitle("Level " + levelNumber);                                                                          //setting title
        this.getPane().clear();                                                                                         //clear last pane
        this.bindTo(level);                                                                                             //setting Level
    }


    //gameLoop
    public void gameLoop() {
        while (levelNumber >= 0) {
            if (this.getPane() instanceof MenuPane && (((MenuPane) this.getPane()).isPlayPressed())) {                  //moving from menu to Plot
                changeLevel();
            }
            JPAZUtilities.delay(50);                                                                               //delay for not often check


            if (this.getPane() instanceof PlotPane && ((PlotPane) this.getPane()).isGoToLevel()) {                      //moving from Plot to level
                changeLevel();
            }
            JPAZUtilities.delay(50);


            if (this.getPane() instanceof GamePane && (((GamePane) this.getPane()).isLevelCompleted() ||
                    ((GamePane) this.getPane()).isRestartLevel())) {                                                    //restarting or moving to next level
                changeLevel();
            }
            JPAZUtilities.delay(50);
        }
    }
}

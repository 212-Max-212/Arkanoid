package org.example;

import sk.upjs.jpaz2.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Window extends JPAZWindow {


    private static final ImageShape LOADING_IMAGE = new ImageShape(Window.class.getResource("/loading.png"));     //loading image
    private int levelNumber;                                                                                            //number of level


    public Window(MenuPane menu) {


        this.setSize(640, 672);
        this.center();
        this.setPane(menu);


        this.setIconImage(new ImageShape("/icon.png"));
        this.setResizable(false);
        this.setTitle("Menu");


        while (!menu.play) {
            JPAZUtilities.delay(0);
        }


        changeLevel();
    }


    //change level
    public void changeLevel() {
        DefaultPane level = null;                                                                                       //pane to change


        //reading file to get level number
        try (Scanner sc = new Scanner(new File("Levels.txt"))) {
            levelNumber = sc.nextInt();
        } catch (FileNotFoundException e) {
            throw new RuntimeException();
        }


        if (levelNumber < 0 || levelNumber > 5) {                                                                       //for wrong input
            return;
        }


        //turtle to set loading image
        Turtle loading = new Turtle();
        loading.setShape(LOADING_IMAGE);
        this.getPane().add(loading);


        //switching levels
        switch (levelNumber) {
            case 0:                                                                                                     //case for PlotPane
                level = new PlotPane();                                                                                 //initialize level


                JPAZUtilities.delay(150);                                                                          //delay to longer loading on screen
                this.setTitle("Plot");                                                                                  //setting title
                this.getPane().remove(loading);                                                                         ////removing loading
                this.setPane(level);                                                                                    //setting PlotPane
                ((PlotPane) level).movingText();                                                                        //moving plot text


                return;                                                                                                 //ending method
            case 1:
                level = new Level_1();                                                                                  //initialize level
                break;                                                                                                  //break switch
            case 2:
                level = new Level_2();
                break;
            case 3:
                level = new Level_3();
                break;
        }


        JPAZUtilities.delay(150);                                                                                  //delay to longer loading on screen
        this.setTitle("Level " + levelNumber);                                                                          //setting title
        this.getPane().remove(loading);                                                                                 //removing loading
        this.setPane(level);                                                                                            //setting level
    }
}

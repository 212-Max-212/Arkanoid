package org.example;

import sk.upjs.jpaz2.*;

public class Launcher {

    public static void main(String[] args) {
        //MainWindow mainWindow = new MainWindow("Menu");
        //GameWindow window = new GameWindow("Arkanoid");
        //Level_1 lvl1 = new Level_1("Level 1");
       JPAZWindow window = new JPAZWindow();
       window.setSize(640,672);
       window.setIconImage(new ImageShape("/icon.png"));
       window.setTitle("Menu");
       window.setPane(new MenuPane());
       boolean play = false;
       while(!play){

       }
    }
}